package p000X;

import com.facebook.user.model.UserKey;

/* renamed from: X.GlM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35147GlM implements HP0 {
    public final /* synthetic */ EWI A00;
    public final /* synthetic */ UserKey A01;
    public final /* synthetic */ String A02;

    public C35147GlM(EWI ewi, UserKey userKey, String str) {
        this.A00 = ewi;
        this.A02 = str;
        this.A01 = userKey;
    }

    @Override // p000X.HP0
    public void C4R() {
        EWI ewi = this.A00;
        EWI.A02(ewi.A05, ewi, this.A02, 2132031663);
        ewi.A0X.remove(this.A01);
        EWI.A07(ewi);
    }

    @Override // p000X.HP0
    public void onSuccess() {
        EWI ewi = this.A00;
        EWI.A03(ewi.A05, ewi, this.A02, 2132031664);
    }
}
