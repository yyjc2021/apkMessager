package p000X;

import android.media.MediaFormat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.libyuv.YUVColorConverter;
import com.google.common.collect.ImmutableSet;
import java.util.List;

/* loaded from: classes10.dex */
public final class RAZ implements InterfaceC56013RuJ {
    public static final ImmutableSet A03;
    public final C53968Qk4 A02 = (C53968Qk4) C272118f.A01(148400);
    public final InterfaceC55907Rs9 A00 = (InterfaceC55907Rs9) AbstractC272018e.A05(68624);
    public final YUVColorConverter A01 = (YUVColorConverter) C272118f.A01(148408);

    static {
        ImmutableSet immutableSetA03 = ImmutableSet.A03(21, 19);
        C24750yX.A0C(immutableSetA03);
        A03 = immutableSetA03;
    }

    @Override // p000X.InterfaceC56013RuJ
    public C54538R9z ANl(long j) {
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56013RuJ
    public C54538R9z ANn(long j) {
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void AUb() {
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Aiu() {
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Am5() {
    }

    @Override // p000X.InterfaceC56013RuJ
    public MediaFormat B3l() {
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56013RuJ
    public int B3s() {
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56013RuJ
    public boolean Bc7() {
        return false;
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Cii(MediaFormat mediaFormat) {
        if (AbstractC50863Ofy.A0q(mediaFormat) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableSet immutableSet = C53968Qk4.A00;
        throw C18N.A0k();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Cij(MediaFormat mediaFormat, List list) {
        Cii(mediaFormat);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Cil(C50932OhE c50932OhE) {
        ImmutableSet immutableSet = C53968Qk4.A00;
        throw C18N.A0k();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void CkU(C54538R9z c54538R9z) {
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void Cmv(C54538R9z c54538R9z) {
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC56013RuJ
    public void DFV(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        C02M.A05("readNextFrame", -1106586432);
        try {
            throw AnonymousClass001.A0P("Required value was null.");
        } catch (Throwable th) {
            C02M.A00(-1603323287);
            throw th;
        }
    }

    @Override // p000X.InterfaceC56013RuJ
    public void release() {
    }
}
