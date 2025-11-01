package com.google.common.base;

import com.google.common.base.CharMatcher;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C18P;

/* loaded from: classes2.dex */
public final class Splitter {
    public final int limit;
    public final Strategy strategy;
    public final CharMatcher trimmer;

    /* renamed from: com.google.common.base.Splitter$5 */
    public class C04045 implements Iterable {
        public final /* synthetic */ Splitter this$0;
        public final /* synthetic */ CharSequence val$sequence;

        public C04045(final Splitter this$0, final CharSequence val$sequence) {
            this.val$sequence = val$sequence;
            this.this$0 = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            Splitter splitter = this.this$0;
            return splitter.strategy.iterator(splitter, this.val$sequence);
        }

        public String toString() {
            Joiner joiner = new Joiner(", ");
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append('[');
            joiner.appendTo(sbA0k, this);
            return C18P.A0p(sbA0k);
        }
    }

    /* loaded from: classes3.dex */
    public abstract class SplittingIterator extends AbstractIterator {
        public int limit;
        public int offset = 0;
        public final CharSequence toSplit;
        public final CharMatcher trimmer;

        public SplittingIterator(Splitter splitter, CharSequence toSplit) {
            this.trimmer = splitter.trimmer;
            this.limit = splitter.limit;
            this.toSplit = toSplit;
        }

        public abstract int separatorEnd(int separatorPosition);

        public abstract int separatorStart(int start);
    }

    /* loaded from: classes3.dex */
    public interface Strategy {
        Iterator iterator(Splitter splitter, CharSequence toSplit);
    }

    public Splitter(Strategy strategy, boolean omitEmptyStrings, CharMatcher trimmer, int limit) {
        this.strategy = strategy;
        this.trimmer = trimmer;
        this.limit = limit;
    }

    /* renamed from: on */
    public static Splitter m409on(final String separator) {
        int length = separator.length();
        Preconditions.checkArgument(AnonymousClass001.A1N(length), "The separator may not be the empty string.");
        return length == 1 ? m408on(separator.charAt(0)) : new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.2
            @Override // com.google.common.base.Splitter.Strategy
            public /* bridge */ /* synthetic */ Iterator iterator(Splitter splitter, CharSequence toSplit) {
                return new SplittingIterator(splitter, toSplit) { // from class: com.google.common.base.Splitter.2.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorEnd(int separatorPosition) {
                        return separatorPosition + separator.length();
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
                    
                        r6 = r6 + 1;
                     */
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public int separatorStart(int start) {
                        int length2 = separator.length();
                        int length3 = this.toSplit.length() - length2;
                        while (start <= length3) {
                            for (int i = 0; i < length2; i++) {
                                if (this.toSplit.charAt(i + start) != separator.charAt(i)) {
                                    break;
                                }
                            }
                            return start;
                        }
                        return -1;
                    }
                };
            }
        }, false, CharMatcher.None.INSTANCE, Integer.MAX_VALUE);
    }

    public List splitToList(CharSequence sequence) {
        Preconditions.checkNotNull(sequence);
        Iterator it = this.strategy.iterator(this, sequence);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (it.hasNext()) {
            arrayListA0t.add(it.next());
        }
        return Collections.unmodifiableList(arrayListA0t);
    }

    /* renamed from: on */
    public static Splitter m408on(char separator) {
        final CharMatcher.C0397Is c0397Is = new CharMatcher.C0397Is(separator);
        return new Splitter(new Strategy() { // from class: com.google.common.base.Splitter.1
            @Override // com.google.common.base.Splitter.Strategy
            public /* bridge */ /* synthetic */ Iterator iterator(Splitter splitter, final CharSequence toSplit) {
                return new SplittingIterator(splitter, toSplit) { // from class: com.google.common.base.Splitter.1.1
                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorEnd(int separatorPosition) {
                        return separatorPosition + 1;
                    }

                    @Override // com.google.common.base.Splitter.SplittingIterator
                    public int separatorStart(int start) {
                        return c0397Is.indexIn(this.toSplit, start);
                    }
                };
            }
        }, false, CharMatcher.None.INSTANCE, Integer.MAX_VALUE);
    }
}
