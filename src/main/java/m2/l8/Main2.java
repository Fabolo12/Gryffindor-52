package m2.l8;

import java.util.ArrayList;
import java.util.List;

public class Main2 {

    static void main() {
        final Box box = new Box(10);
        showBoxInfo(box);
        /*final ChildBox childBox = new ChildBox(10);
        showBoxInfo(childBox);
        childBox.childValue = 20;
        showBoxInfo(childBox);*/

        final BoxRecord boxRecord = new BoxRecord(10);
        System.out.println("Box record value: " + boxRecord.value());


        final List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);

        final BoxList boxList = new BoxList(numbers);
        System.out.println("Box list values: " + boxList.getValues());

        boxList.getValues().clear();
        System.out.println("Box list values after clear: " + boxList.getValues());

        numbers.clear();
        System.out.println("Box list values after clear: " + boxList.getValues());

        final BoxRecordList boxRecordList = new BoxRecordList(numbers);
        boxRecordList.values().clear();
        System.out.println("Box record list values after clear: " + boxRecordList.values());
    }

    private static void showBoxInfo(final Box box) {
        System.out.println("Box value: " + box.getValue());
    }

    static final class Box {
        private final int value;

        public Box(final int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }
    }

    record BoxRecord(int value) {
    }

    static final class BoxList {
        private final List<Integer> values;

        public BoxList(final List<Integer> values) {
            this.values = new ArrayList<>(values);
        }

        public List<Integer> getValues() {
            return new ArrayList<>(values);
        }
    }

    record BoxRecordList(List<Integer> values) {
    }

    /*static class ChildBox extends Box {

        public int childValue;

        public ChildBox(final int value) {
            super(value);
            childValue = value;
        }

        @Override
        public int getValue() {
            return childValue;
        }
    }*/
}
