package p000X;

import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.HnF, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37312HnF extends FrameLayout implements InterfaceC44576Kyw {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public LithoView A04;
    public JMI A05;
    public JMO A06;
    public ThreadKey A07;
    public PlayerOrigin A08;
    public C6IC A09;
    public C188728ux A0A;
    public Integer A0B;
    public String A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;

    public static final C167327sI A00(C37312HnF c37312HnF) {
        String str = c37312HnF.A0C;
        if (str != null) {
            return ((C131276Fw) C273418w.A0D(c37312HnF.A03)).A06(c37312HnF.A08, str);
        }
        return null;
    }

    public static final void A01(C37312HnF c37312HnF) {
        C167327sI c167327sIA00;
        EnumC105054wK enumC105054wK;
        C167327sI c167327sIA002;
        if (c37312HnF.A0E && c37312HnF.A0F) {
            c37312HnF.A0E = false;
            if (C18N.A1X(C1CO.A08(), 36322997987856071L) && C18N.A1X(C1CO.A08(), 36322997987987144L) && (c167327sIA002 = A00(c37312HnF)) != null) {
                c167327sIA002.Cub(EnumC105054wK.A18, 0);
            }
            if (C18N.A1X(C1CO.A08(), 36322997987790534L)) {
                ((C131276Fw) C273418w.A0D(c37312HnF.A03)).A0H(A00(c37312HnF), C17700kr.A00);
                c167327sIA00 = A00(c37312HnF);
                if (c167327sIA00 == null) {
                    return;
                } else {
                    enumC105054wK = EnumC105054wK.A18;
                }
            } else {
                c167327sIA00 = A00(c37312HnF);
                if (c167327sIA00 == null) {
                    return;
                } else {
                    enumC105054wK = EnumC105054wK.A2g;
                }
            }
            c167327sIA00.ChJ(enumC105054wK);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    @Override // p000X.InterfaceC44576Kyw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IFJ BNZ() {
        boolean z;
        C167327sI c167327sIA00 = A00(this);
        if (c167327sIA00 != null) {
            z = c167327sIA00.isPlaying();
        }
        C167327sI c167327sIA002 = A00(this);
        return new IFJ(c167327sIA002 != null ? c167327sIA002.Ahp() : 0, z, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    @Override // p000X.InterfaceC44576Kyw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public IFJ BNa() {
        boolean z;
        C167327sI c167327sIA00 = A00(this);
        if (c167327sIA00 != null) {
            z = c167327sIA00.isPlaying();
        }
        C167327sI c167327sIA002 = A00(this);
        return new IFJ(c167327sIA002 != null ? c167327sIA002.Ahp() : 0, z, 2);
    }

    @Override // p000X.InterfaceC44576Kyw
    public void BSK() {
        C6IC c6icA14;
        C167327sI c167327sIA00 = A00(this);
        if (c167327sIA00 == null || (c6icA14 = c167327sIA00.A14()) == null) {
            return;
        }
        c6icA14.A0A(new C6IH(false));
    }

    @Override // p000X.InterfaceC44576Kyw
    public void ChY(int i) {
        String str;
        this.A0E = true;
        if (((C40900JXd) C273418w.A0D(this.A01)).A01(this.A07) && (str = this.A0C) != null) {
            ((C131276Fw) C273418w.A0D(this.A03)).A04(str);
        }
        A01(this);
    }

    @Override // p000X.InterfaceC44576Kyw
    public void D9a() {
        C6IC c6icA14;
        C167327sI c167327sIA00 = A00(this);
        if (c167327sIA00 == null || (c6icA14 = c167327sIA00.A14()) == null) {
            return;
        }
        c6icA14.A0A(new C6IH(true));
    }
}
