package com.google.common.base;

import java.io.IOException;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.Map;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0RU;

/* loaded from: classes2.dex */
public class Joiner {
    public final String separator;

    /* renamed from: com.google.common.base.Joiner$1 */
    /* loaded from: classes3.dex */
    public class C03991 extends Joiner {
        public final /* synthetic */ Joiner this$0;
        public final /* synthetic */ String val$nullText;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03991(final Joiner this$0, Joiner prototype, final String val$nullText) {
            super(prototype);
            this.val$nullText = val$nullText;
            this.this$0 = this$0;
        }

        @Override // com.google.common.base.Joiner
        public CharSequence toString(Object part) {
            return part == null ? this.val$nullText : this.this$0.toString(part);
        }
    }

    /* renamed from: com.google.common.base.Joiner$2 */
    public class C04002 extends Joiner {
        public C04002(Joiner prototype) {
            super(prototype);
        }

        @Override // com.google.common.base.Joiner
        public Appendable appendTo(Appendable appendable, Iterator parts) throws IOException {
            Preconditions.checkNotNull(appendable, "appendable");
            Preconditions.checkNotNull(parts, "parts");
            while (true) {
                if (!parts.hasNext()) {
                    break;
                }
                Object next = parts.next();
                if (next != null) {
                    appendable.append(Joiner.this.toString(next));
                    break;
                }
            }
            while (parts.hasNext()) {
                Object next2 = parts.next();
                if (next2 != null) {
                    appendable.append(Joiner.this.separator);
                    appendable.append(Joiner.this.toString(next2));
                }
            }
            return appendable;
        }

        @Override // com.google.common.base.Joiner
        public String join(Iterable parts) {
            Iterator it = parts.iterator();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            try {
                appendTo(sbA0k, it);
                return sbA0k.toString();
            } catch (IOException e) {
                throw AnonymousClass001.A0J(e);
            }
        }
    }

    /* renamed from: com.google.common.base.Joiner$3 */
    /* loaded from: classes3.dex */
    public class C04013 extends AbstractList<Object> {
        public final /* synthetic */ Object val$first;
        public final /* synthetic */ Object[] val$rest;
        public final /* synthetic */ Object val$second;

        public C04013(final Object[] val$rest, final Object val$first, final Object val$second) {
            val$rest = val$rest;
            val$first = val$first;
            val$second = val$second;
        }

        @Override // java.util.AbstractList, java.util.List
        public Object get(int index) {
            return index != 0 ? index != 1 ? val$rest[index - 2] : val$second : val$first;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return val$rest.length + 2;
        }
    }

    /* loaded from: classes4.dex */
    public final class MapJoiner {
        public Joiner joiner;
        public String keyValueSeparator;

        public StringBuilder appendTo(StringBuilder builder, Iterator entries) {
            try {
                Preconditions.checkNotNull(builder);
                if (entries.hasNext()) {
                    while (true) {
                        Map.Entry entryA13 = AnonymousClass001.A13(entries);
                        builder.append(this.joiner.toString(entryA13.getKey()));
                        builder.append((CharSequence) this.keyValueSeparator);
                        builder.append(this.joiner.toString(entryA13.getValue()));
                        if (!entries.hasNext()) {
                            break;
                        }
                        builder.append((CharSequence) this.joiner.separator);
                    }
                }
                return builder;
            } catch (IOException e) {
                throw new AssertionError(e);
            }
        }
    }

    public Joiner(String separator) {
        if (separator != null) {
            this.separator = separator;
        } else {
            Preconditions.checkNotNull(separator);
            throw C0RU.createAndThrow();
        }
    }

    /* renamed from: on */
    public static Joiner m406on(String separator) {
        return new Joiner(AnonymousClass000.A00(152));
    }

    public Appendable appendTo(Appendable appendable, Iterator parts) throws IOException {
        if (parts.hasNext()) {
            while (true) {
                appendable.append(toString(parts.next()));
                if (!parts.hasNext()) {
                    break;
                }
                appendable.append(this.separator);
            }
        }
        return appendable;
    }

    public String join(Iterable parts) {
        Iterator it = parts.iterator();
        StringBuilder sb = new StringBuilder();
        try {
            appendTo(sb, it);
            return sb.toString();
        } catch (IOException e) {
            throw AnonymousClass001.A0J(e);
        }
    }

    public CharSequence toString(Object part) {
        part.getClass();
        return part instanceof CharSequence ? (CharSequence) part : part.toString();
    }

    public Joiner(Joiner prototype) {
        this.separator = prototype.separator;
    }

    /* renamed from: on */
    public static Joiner m405on(char separator) {
        return new Joiner(String.valueOf(separator));
    }

    public final StringBuilder appendTo(StringBuilder builder, Iterable parts) {
        try {
            appendTo(builder, parts.iterator());
            return builder;
        } catch (IOException e) {
            throw AnonymousClass001.A0J(e);
        }
    }
}
