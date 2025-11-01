package p000X;

import android.os.Parcel;
import android.os.Parcelable;
import java.lang.ref.WeakReference;

/* renamed from: X.0fl */
/* loaded from: classes.dex */
public final class C15700fl extends AbstractC15690fk {
    public C15600fb A00;
    public C15720fn A01;

    @Override // p000X.AbstractC15690fk
    public /* bridge */ /* synthetic */ Parcelable A00(Object obj) {
        Parcel parcel = (Parcel) obj;
        C15720fn c15720fn = this.A01;
        if (c15720fn == null) {
            return null;
        }
        return c15720fn.A01(parcel);
    }

    @Override // p000X.AbstractC15690fk
    public /* bridge */ /* synthetic */ boolean A02(int i) {
        return this.A00.A01();
    }

    @Override // p000X.AbstractC15690fk
    public /* bridge */ /* synthetic */ boolean A04(AbstractC15740fp abstractC15740fp, Object obj) {
        AnonymousClass066.A04(!abstractC15740fp.A0A);
        abstractC15740fp.A09 = obj != null ? new WeakReference(obj) : null;
        abstractC15740fp.A0B = true;
        return true;
    }
}
