package p000X;

import android.util.Pair;
import com.facebook.java2js.JSValue;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* renamed from: X.Kan, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43205Kan implements Iterator {
    public int A00 = 0;
    public final /* synthetic */ JSValue A01;
    public final /* synthetic */ String[] A02;

    public C43205Kan(JSValue jSValue, String[] strArr) {
        this.A01 = jSValue;
        this.A02 = strArr;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.A00 < this.A02.length;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ Object next() {
        int i = this.A00;
        String[] strArr = this.A02;
        if (i >= strArr.length) {
            throw new NoSuchElementException();
        }
        this.A00 = i + 1;
        String str = strArr[i];
        return Pair.create(str, JSValue.access$000(this.A01, str));
    }

    @Override // java.util.Iterator
    public void remove() {
        throw AnonymousClass001.A0p();
    }
}
