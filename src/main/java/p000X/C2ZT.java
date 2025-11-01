package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.2ZT */
/* loaded from: classes2.dex */
public final class C2ZT implements C4AE {
    public final Context A00;
    public final EnumC45771zl A01;
    public final C273418w A02;
    public final Integer A03;

    public C2ZT(Context context, EnumC45771zl enumC45771zl, Integer num) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A01 = enumC45771zl;
        this.A03 = num;
        this.A02 = C273518x.A00(16710);
    }

    @Override // p000X.C4AE
    public Drawable CsA(FbUserSession fbUserSession, C4F8 c4f8) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c4f8, 1);
        if (!(c4f8 instanceof C2ZU)) {
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        EnumC34131dQ enumC34131dQ = ((C2ZU) c4f8).A00;
        Integer num = this.A03;
        Drawable drawable = num == null ? this.A00.getDrawable(((C45761zk) this.A02.A00.get()).A05(enumC34131dQ, this.A01)) : ((C45761zk) C273418w.A0D(this.A02)).A0B(enumC34131dQ, this.A01, num.intValue());
        if (drawable != null) {
            return drawable;
        }
        throw C18N.A0j();
    }
}
