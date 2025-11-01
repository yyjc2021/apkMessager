package p000X;

/* renamed from: X.Rzu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56302Rzu extends AbstractC59906Tzf {
    public static final long serialVersionUID = -5502432239815349361L;
    public final UAb downstream;
    public Object value;

    public C56302Rzu(UAb uAb) {
        this.downstream = uAb;
    }

    @Override // p000X.InterfaceC60208UDn
    public final int CrM() {
        lazySet(8);
        return 2;
    }

    @Override // p000X.UAO
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        set(4);
        this.value = null;
    }

    @Override // p000X.UAO
    public final Object poll() {
        if (get() != 16) {
            return null;
        }
        Object obj = this.value;
        this.value = null;
        lazySet(32);
        return obj;
    }
}
