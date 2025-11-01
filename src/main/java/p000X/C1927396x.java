package p000X;

import com.facebook.messaging.avatar.plugins.dataload.thread.AvatarInThreadDataLoad;

/* renamed from: X.96x */
/* loaded from: classes5.dex */
public final class C1927396x implements InterfaceC90424Jx {
    public final C273418w A00 = C273518x.A00(67668);
    public final AnonymousClass973 A01;

    public C1927396x(AnonymousClass973 anonymousClass973) {
        this.A01 = anonymousClass973;
    }

    @Override // p000X.InterfaceC90424Jx
    public void AVq(C476527w c476527w) {
        C24750yX.A0G(c476527w, 0);
        c476527w.A00(36);
        c476527w.A00(37);
        c476527w.A00(35);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00d7  */
    @Override // p000X.InterfaceC90424Jx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AVr(C4GI c4gi) {
        C180548eO c180548eO;
        String str;
        C186308pm c186308pm;
        char c;
        Object obj;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        C24750yX.A0G(c4gi, 0);
        int iAVp = c4gi.AVp();
        if (iAVp != 36) {
            if (iAVp == 37) {
                AvatarInThreadDataLoad avatarInThreadDataLoad = this.A01.A00;
                if (!avatarInThreadDataLoad.A02) {
                    return;
                }
                c180548eO = avatarInThreadDataLoad.A0A;
                str = "avatarStickerJudgedEvent";
            } else {
                if (iAVp != 35) {
                    return;
                }
                AvatarInThreadDataLoad avatarInThreadDataLoad2 = this.A01.A00;
                if (!avatarInThreadDataLoad2.A02) {
                    return;
                }
                c180548eO = avatarInThreadDataLoad2.A0A;
                str = "avatarHotLikeHasMappingForMessageEvent";
            }
            c180548eO.A03(c4gi, str);
            return;
        }
        AAS aas = (AAS) c4gi;
        C24750yX.A0G(aas, 0);
        AvatarInThreadDataLoad avatarInThreadDataLoad3 = this.A01.A00;
        switch (aas.A00.intValue()) {
            case 0:
                c186308pm = avatarInThreadDataLoad3.A00;
                obj = c186308pm.A00;
                z = c186308pm.A04;
                z2 = c186308pm.A06;
                z3 = c186308pm.A09;
                z4 = c186308pm.A08;
                z5 = c186308pm.A01;
                z6 = true;
                z7 = c186308pm.A07;
                z8 = c186308pm.A0A;
                z9 = c186308pm.A02;
                z10 = c186308pm.A03;
                C186308pm c186308pm2 = new C186308pm(obj, 0, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
                avatarInThreadDataLoad3.A00 = c186308pm2;
                if (avatarInThreadDataLoad3.A02) {
                    return;
                }
                avatarInThreadDataLoad3.A0A.A03(c186308pm2, "avatarNuxEligibility");
                return;
            case 1:
                c186308pm = avatarInThreadDataLoad3.A00;
                obj = c186308pm.A00;
                z = c186308pm.A04;
                z2 = c186308pm.A06;
                z3 = c186308pm.A09;
                z4 = c186308pm.A08;
                z5 = c186308pm.A01;
                z6 = c186308pm.A05;
                z7 = true;
                z8 = c186308pm.A0A;
                z9 = c186308pm.A02;
                z10 = c186308pm.A03;
                C186308pm c186308pm22 = new C186308pm(obj, 0, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
                avatarInThreadDataLoad3.A00 = c186308pm22;
                if (avatarInThreadDataLoad3.A02) {
                }
                break;
            case 2:
                c186308pm = avatarInThreadDataLoad3.A00;
                obj = c186308pm.A00;
                z = c186308pm.A04;
                z2 = c186308pm.A06;
                z3 = c186308pm.A09;
                z4 = c186308pm.A08;
                z5 = c186308pm.A01;
                z6 = c186308pm.A05;
                z7 = c186308pm.A07;
                z8 = true;
                z9 = c186308pm.A02;
                z10 = c186308pm.A03;
                C186308pm c186308pm222 = new C186308pm(obj, 0, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
                avatarInThreadDataLoad3.A00 = c186308pm222;
                if (avatarInThreadDataLoad3.A02) {
                }
                break;
            case 3:
                c186308pm = avatarInThreadDataLoad3.A00;
                c = '\u07fd';
                obj = c186308pm.A00;
                z = (c & 2) != 0 ? c186308pm.A04 : false;
                z2 = (c & 4) != 0 ? c186308pm.A06 : false;
                z3 = (c & '\b') != 0 ? c186308pm.A09 : false;
                z4 = (c & 16) != 0 ? c186308pm.A08 : false;
                z5 = (c & ' ') != 0 ? c186308pm.A01 : false;
                z6 = c186308pm.A05;
                z7 = c186308pm.A07;
                z8 = c186308pm.A0A;
                z9 = c186308pm.A02;
                z10 = c186308pm.A03;
                C186308pm c186308pm2222 = new C186308pm(obj, 0, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
                avatarInThreadDataLoad3.A00 = c186308pm2222;
                if (avatarInThreadDataLoad3.A02) {
                }
                break;
            case 4:
                c186308pm = avatarInThreadDataLoad3.A00;
                c = '\u07fb';
                obj = c186308pm.A00;
                if ((c & 2) != 0) {
                }
                if ((c & 4) != 0) {
                }
                if ((c & '\b') != 0) {
                }
                if ((c & 16) != 0) {
                }
                if ((c & ' ') != 0) {
                }
                z6 = c186308pm.A05;
                z7 = c186308pm.A07;
                z8 = c186308pm.A0A;
                z9 = c186308pm.A02;
                z10 = c186308pm.A03;
                C186308pm c186308pm22222 = new C186308pm(obj, 0, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
                avatarInThreadDataLoad3.A00 = c186308pm22222;
                if (avatarInThreadDataLoad3.A02) {
                }
                break;
            case 5:
                c186308pm = avatarInThreadDataLoad3.A00;
                c = '\u07f7';
                obj = c186308pm.A00;
                if ((c & 2) != 0) {
                }
                if ((c & 4) != 0) {
                }
                if ((c & '\b') != 0) {
                }
                if ((c & 16) != 0) {
                }
                if ((c & ' ') != 0) {
                }
                z6 = c186308pm.A05;
                z7 = c186308pm.A07;
                z8 = c186308pm.A0A;
                z9 = c186308pm.A02;
                z10 = c186308pm.A03;
                C186308pm c186308pm222222 = new C186308pm(obj, 0, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
                avatarInThreadDataLoad3.A00 = c186308pm222222;
                if (avatarInThreadDataLoad3.A02) {
                }
                break;
            case 6:
                c186308pm = avatarInThreadDataLoad3.A00;
                c = '\u07ef';
                obj = c186308pm.A00;
                if ((c & 2) != 0) {
                }
                if ((c & 4) != 0) {
                }
                if ((c & '\b') != 0) {
                }
                if ((c & 16) != 0) {
                }
                if ((c & ' ') != 0) {
                }
                z6 = c186308pm.A05;
                z7 = c186308pm.A07;
                z8 = c186308pm.A0A;
                z9 = c186308pm.A02;
                z10 = c186308pm.A03;
                C186308pm c186308pm2222222 = new C186308pm(obj, 0, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
                avatarInThreadDataLoad3.A00 = c186308pm2222222;
                if (avatarInThreadDataLoad3.A02) {
                }
                break;
            case 7:
                c186308pm = avatarInThreadDataLoad3.A00;
                obj = c186308pm.A00;
                z = c186308pm.A04;
                z2 = c186308pm.A06;
                z3 = c186308pm.A09;
                z4 = c186308pm.A08;
                z5 = c186308pm.A01;
                z6 = c186308pm.A05;
                z7 = c186308pm.A07;
                z8 = c186308pm.A0A;
                z9 = true;
                z10 = c186308pm.A03;
                C186308pm c186308pm22222222 = new C186308pm(obj, 0, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
                avatarInThreadDataLoad3.A00 = c186308pm22222222;
                if (avatarInThreadDataLoad3.A02) {
                }
                break;
            case 8:
                C186308pm c186308pm3 = avatarInThreadDataLoad3.A00;
                obj = c186308pm3.A00;
                z = c186308pm3.A04;
                z2 = c186308pm3.A06;
                z3 = c186308pm3.A09;
                z4 = c186308pm3.A08;
                z5 = c186308pm3.A01;
                z6 = c186308pm3.A05;
                z7 = c186308pm3.A07;
                z8 = c186308pm3.A0A;
                z9 = c186308pm3.A02;
                z10 = true;
                C186308pm c186308pm222222222 = new C186308pm(obj, 0, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
                avatarInThreadDataLoad3.A00 = c186308pm222222222;
                if (avatarInThreadDataLoad3.A02) {
                }
                break;
            case 9:
                c186308pm = avatarInThreadDataLoad3.A00;
                c = '\u07df';
                obj = c186308pm.A00;
                if ((c & 2) != 0) {
                }
                if ((c & 4) != 0) {
                }
                if ((c & '\b') != 0) {
                }
                if ((c & 16) != 0) {
                }
                if ((c & ' ') != 0) {
                }
                z6 = c186308pm.A05;
                z7 = c186308pm.A07;
                z8 = c186308pm.A0A;
                z9 = c186308pm.A02;
                z10 = c186308pm.A03;
                C186308pm c186308pm2222222222 = new C186308pm(obj, 0, z, z2, z3, z4, z5, z6, z7, z8, z9, z10);
                avatarInThreadDataLoad3.A00 = c186308pm2222222222;
                if (avatarInThreadDataLoad3.A02) {
                }
                break;
            default:
                throw C18N.A16();
        }
    }
}
