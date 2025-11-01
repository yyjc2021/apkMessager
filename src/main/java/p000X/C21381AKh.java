package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.AKh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21381AKh implements InterfaceC22233AiB {
    public final Context A00;
    public final FbUserSession A01;
    public final Integer A02 = C0RG.A08;

    public C21381AKh(FbUserSession fbUserSession, Context context) {
        this.A00 = context;
        this.A01 = fbUserSession;
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean Adm() {
        return true;
    }

    @Override // p000X.InterfaceC22233AiB
    public Integer Av2() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ EnumC78663l7 Avx() {
        return null;
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ int BEc(Context context, InterfaceC22179Ah8 interfaceC22179Ah8, InterfaceC164647mX interfaceC164647mX) {
        C18P.A1J(context, interfaceC22179Ah8);
        return interfaceC22179Ah8.BEe(context);
    }

    @Override // p000X.InterfaceC22233AiB
    public CharSequence BEd(InterfaceC21908AcS interfaceC21908AcS) {
        return C18N.A0t(this.A00, 2132030068);
    }

    @Override // p000X.InterfaceC22233AiB
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        BWO bwo = (BWO) AbstractC165617oR.A0f(interfaceC21908AcS, 0).B09(AM8.A00);
        return (C18N.A1X(C1CO.A08(), 36318990788934501L) || C18N.A1X(C1CO.A08(), 36318990789000038L)) && bwo != null && C18O.A1Y(bwo.A01, true);
    }

    @Override // p000X.InterfaceC22233AiB
    public /* synthetic */ void C7B() {
    }
}
