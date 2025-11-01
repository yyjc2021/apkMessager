package p000X;

/* renamed from: X.05C, reason: invalid class name */
/* loaded from: classes.dex */
public final class C05C extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() {
        return -1;
    }

    public int A00() {
        Number number = (Number) get();
        int iIntValue = (number == null ? -1 : number.intValue()) + 1;
        set(Integer.valueOf(iIntValue));
        return iIntValue;
    }
}
