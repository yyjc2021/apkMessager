package com.google.common.base;

import java.util.Arrays;
import p000X.AbstractC44809L6o;
import p000X.AnonymousClass001;
import p000X.C0RU;

/* loaded from: classes2.dex */
public abstract class MoreObjects {
    public static Object firstNonNull(Object first, Object second) {
        if (first != null) {
            return first;
        }
        if (second != null) {
            return second;
        }
        throw AnonymousClass001.A0R("Both parameters are null");
    }

    public static ToStringHelper toStringHelper(Object self) {
        return new ToStringHelper(self.getClass().getSimpleName());
    }

    public final class ToStringHelper {
        public final String className;
        public final ValueHolder holderHead;
        public ValueHolder holderTail;
        public boolean omitNullValues;

        public final class UnconditionalValueHolder extends ValueHolder {
        }

        public class ValueHolder {
            public String name;
            public ValueHolder next;
            public Object value;
        }

        public ToStringHelper(String className) {
            ValueHolder valueHolder = new ValueHolder();
            this.holderHead = valueHolder;
            this.holderTail = valueHolder;
            this.omitNullValues = false;
            if (className != null) {
                this.className = className;
            } else {
                Preconditions.checkNotNull(className);
                throw C0RU.createAndThrow();
            }
        }

        private ToStringHelper addUnconditionalHolder(String name, Object value) {
            UnconditionalValueHolder unconditionalValueHolder = new UnconditionalValueHolder();
            this.holderTail.next = unconditionalValueHolder;
            this.holderTail = unconditionalValueHolder;
            unconditionalValueHolder.value = value;
            unconditionalValueHolder.name = name;
            return this;
        }

        public ToStringHelper add(String name, Object value) {
            ValueHolder valueHolder = new ValueHolder();
            this.holderTail.next = valueHolder;
            this.holderTail = valueHolder;
            valueHolder.value = value;
            valueHolder.name = name;
            return this;
        }

        public ToStringHelper addValue(Object value) {
            ValueHolder valueHolder = new ValueHolder();
            this.holderTail.next = valueHolder;
            this.holderTail = valueHolder;
            valueHolder.value = value;
            return this;
        }

        public String toString() {
            boolean z = this.omitNullValues;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.className);
            sb.append('{');
            String str = "";
            for (ValueHolder valueHolder = this.holderHead.next; valueHolder != null; valueHolder = valueHolder.next) {
                Object obj = valueHolder.value;
                if ((valueHolder instanceof UnconditionalValueHolder) || obj != null || !z) {
                    sb.append(str);
                    String str2 = valueHolder.name;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        public ToStringHelper add(String name, float value) {
            addUnconditionalHolder(AbstractC44809L6o.A00(460), String.valueOf(value));
            return this;
        }

        public ToStringHelper add(String name, double value) {
            addUnconditionalHolder("psnr", String.valueOf(value));
            return this;
        }

        public ToStringHelper add(String name, int value) {
            addUnconditionalHolder(name, String.valueOf(value));
            return this;
        }

        public ToStringHelper add(String name, long value) {
            addUnconditionalHolder(name, String.valueOf(value));
            return this;
        }

        public ToStringHelper add(String name, boolean value) {
            addUnconditionalHolder(name, String.valueOf(value));
            return this;
        }
    }

    public static ToStringHelper toStringHelper(Class clazz) {
        return new ToStringHelper(clazz.getSimpleName());
    }
}
