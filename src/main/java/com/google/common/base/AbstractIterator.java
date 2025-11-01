package com.google.common.base;

import com.google.common.base.Splitter;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p000X.AnonymousClass001;
import p000X.C0RU;

/* loaded from: classes3.dex */
public abstract class AbstractIterator implements Iterator {
    public Object next;
    public State state = State.NOT_READY;

    /* loaded from: classes2.dex */
    public enum State {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int iSeparatorEnd;
        State state = this.state;
        State state2 = State.FAILED;
        if (state == state2) {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
        int iOrdinal = state.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 2) {
                this.state = state2;
                Splitter.SplittingIterator splittingIterator = (Splitter.SplittingIterator) this;
                int i = splittingIterator.offset;
                while (true) {
                    int i2 = splittingIterator.offset;
                    if (i2 == -1) {
                        splittingIterator.state = State.DONE;
                        string = null;
                        break;
                    }
                    int iSeparatorStart = splittingIterator.separatorStart(i2);
                    if (iSeparatorStart == -1) {
                        iSeparatorStart = splittingIterator.toSplit.length();
                        splittingIterator.offset = -1;
                        iSeparatorEnd = -1;
                    } else {
                        iSeparatorEnd = splittingIterator.separatorEnd(iSeparatorStart);
                        splittingIterator.offset = iSeparatorEnd;
                    }
                    if (iSeparatorEnd == i) {
                        int i3 = iSeparatorEnd + 1;
                        splittingIterator.offset = i3;
                        if (i3 > splittingIterator.toSplit.length()) {
                            splittingIterator.offset = -1;
                        }
                    } else {
                        while (i < iSeparatorStart && splittingIterator.trimmer.matches(splittingIterator.toSplit.charAt(i))) {
                            i++;
                        }
                        while (iSeparatorStart > i && splittingIterator.trimmer.matches(splittingIterator.toSplit.charAt(iSeparatorStart - 1))) {
                            iSeparatorStart--;
                        }
                        int i4 = splittingIterator.limit;
                        if (i4 == 1) {
                            iSeparatorStart = splittingIterator.toSplit.length();
                            splittingIterator.offset = -1;
                            while (iSeparatorStart > i) {
                                int i5 = iSeparatorStart - 1;
                                if (!splittingIterator.trimmer.matches(splittingIterator.toSplit.charAt(i5))) {
                                    break;
                                }
                                iSeparatorStart = i5;
                            }
                        } else {
                            splittingIterator.limit = i4 - 1;
                        }
                        string = splittingIterator.toSplit.subSequence(i, iSeparatorStart).toString();
                    }
                }
                this.next = string;
                if (this.state != State.DONE) {
                    this.state = State.READY;
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.state = State.NOT_READY;
        Object obj = this.next;
        this.next = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw AnonymousClass001.A0p();
    }
}
