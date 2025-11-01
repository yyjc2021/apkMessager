package com.facebook.p104rp.platform.metaai.messenger;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.camera.gen.Camera;
import com.facebook.rsys.litecamera.LiteCameraProxy;
import com.facebook.rsys.log.gen.RslogApi;
import com.facebook.rtc.logging.connectfunnel.logger.gen.ConnectFunnel;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function0;
import p000X.AG8;
import p000X.AbstractC165597oP;
import p000X.AbstractC272018e;
import p000X.AbstractC93724aA;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.BR2;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C177288Ry;
import p000X.C18N;
import p000X.C18P;
import p000X.C191228zL;
import p000X.C1CO;
import p000X.C200759fm;
import p000X.C201509hJ;
import p000X.C208009u4;
import p000X.C22477AmH;
import p000X.C22687Apn;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C28997Dkn;
import p000X.C29071Hm;
import p000X.C42811uK;
import p000X.C51678OxX;
import p000X.C53471QIv;
import p000X.C54502R8k;
import p000X.C55039RYc;
import p000X.C78343kV;
import p000X.C8O7;
import p000X.C8PU;
import p000X.C8Qg;
import p000X.C8RR;
import p000X.InterfaceC09350Kg;
import p000X.P10;
import p000X.P4A;
import p000X.QPU;
import p000X.R2K;
import p000X.R4L;
import p000X.R7L;
import p000X.RYX;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class MessengerMetaAiRsysDelegate {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C201509hJ A05;

    @NeverInline
    public MessengerMetaAiRsysDelegate(Context context, FbUserSession fbUserSession, C201509hJ c201509hJ) {
        C18P.A1J(fbUserSession, c201509hJ);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = c201509hJ;
        this.A04 = C273318u.A00(147520);
        this.A02 = C273318u.A00(16419);
        this.A03 = C18N.A0L();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BR2 A00() {
        boolean z;
        C28051Cd c28051CdA00 = new C29071Hm(this.A01).A00(AbstractC93724aA.A00(1509));
        long jA0B = C18N.A0B(C1CO.A08(), 36604004809055269L);
        if (!C18N.A1X(C1CO.A08(), 36325665161108166L)) {
            z = C273418w.A0B(this.A03).Ac7(c28051CdA00, false);
        }
        return new BR2(jA0B, 1, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(P10 p10, InterfaceC09350Kg interfaceC09350Kg) {
        C28997Dkn c28997Dkn;
        MessengerMetaAiRsysDelegate messengerMetaAiRsysDelegate;
        P4A p4a;
        P10 p102 = p10;
        if (C28997Dkn.A00(12, interfaceC09350Kg)) {
            c28997Dkn = (C28997Dkn) interfaceC09350Kg;
            int i = c28997Dkn.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c28997Dkn.A00 = i - Integer.MIN_VALUE;
            } else {
                c28997Dkn = new C28997Dkn(this, interfaceC09350Kg, 12);
            }
        }
        Object objA0F = c28997Dkn.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c28997Dkn.A00;
        if (i2 == 0) {
            C0AX.A01(objA0F);
            ConnectFunnel.CProxy.markPoint(p102.A07, 7, null);
            C8Qg c8Qg = (C8Qg) C273418w.A0D(this.A04);
            FbUserSession fbUserSession = this.A01;
            c28997Dkn.A01 = this;
            c28997Dkn.A02 = p102;
            c28997Dkn.A00 = 1;
            String str = C42811uK.__redex_internal_original_name;
            C42811uK c42811uK = new C42811uK(1, C0AV.A02(c28997Dkn));
            c42811uK.A0G();
            c8Qg.A00(fbUserSession, new AG8(c8Qg, c42811uK));
            objA0F = c42811uK.A0F();
            if (objA0F == c0ay) {
                return c0ay;
            }
            messengerMetaAiRsysDelegate = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                p102 = (P10) c28997Dkn.A01;
                C0AX.A01(objA0F);
                if (objA0F != null && !(objA0F instanceof C8PU)) {
                    p102.A0F.invoke(objA0F);
                }
                return objA0F;
            }
            p102 = (P10) c28997Dkn.A02;
            messengerMetaAiRsysDelegate = (MessengerMetaAiRsysDelegate) c28997Dkn.A01;
            C0AX.A01(objA0F);
        }
        C8RR c8rr = (C8RR) objA0F;
        String str2 = p102.A07;
        ConnectFunnel.CProxy.markPoint(str2, 8, null);
        if (c8rr == null) {
            C78343kV.A03.A05("MetaAiRsysDelegate", AnonymousClass001.A0Z(c8rr, "no valid RtcEngine to start call: ", AnonymousClass001.A0k()), new Object[0]);
            return null;
        }
        C22477AmH c22477AmH = new C22477AmH(17, messengerMetaAiRsysDelegate, p102);
        boolean z = p102.A0G;
        if (z) {
            FbUserSession fbUserSession2 = messengerMetaAiRsysDelegate.A01;
            Context context = messengerMetaAiRsysDelegate.A00;
            String strA00 = AbstractC165597oP.A00(615);
            RYX ryx = new RYX();
            ryx.A01 = fbUserSession2;
            ryx.A00 = context;
            ryx.A02 = strA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LiteCameraProxy liteCameraProxy = new LiteCameraProxy();
            liteCameraProxy.A05 = Camera.FRONT_FACING_CAMERA.identifier;
            liteCameraProxy.A02 = 384;
            liteCameraProxy.A01 = HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT;
            liteCameraProxy.A06 = AnonymousClass001.A0t();
            liteCameraProxy.A0C = true;
            liteCameraProxy.A00 = -1;
            liteCameraProxy.A0A = true;
            liteCameraProxy.A0D = true;
            liteCameraProxy.A0B = true;
            liteCameraProxy.A08 = ryx;
            R4L r4l = new R4L(liteCameraProxy);
            QPU qpu = new QPU();
            qpu.A00 = r4l;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            liteCameraProxy.A03 = qpu;
            C55039RYc c55039RYc = new C55039RYc(liteCameraProxy);
            liteCameraProxy.A07 = c55039RYc;
            R2K r2k = new R2K(liteCameraProxy);
            R7L r7l = ((C53471QIv) c55039RYc.get()).A00;
            r7l.A0A(r2k);
            ((C51678OxX) R7L.A00(r7l)).A0R = true;
            r7l.A0D(true);
            liteCameraProxy.A06.add(r2k);
            liteCameraProxy.A00 = 0;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            p4a = liteCameraProxy;
        } else {
            p4a = new P4A();
        }
        AbstractC272018e.A05(68205);
        C8O7 c8o7 = new C8O7(messengerMetaAiRsysDelegate.A01);
        ConnectFunnel.CProxy.markPoint(str2, 9, null);
        C177288Ry c177288Ry = p102.A02;
        c177288Ry.A00[3747] = 0;
        RslogApi.CProxy.consoleLog(0, "Meta AI: startSession");
        String str3 = p102.A08;
        String str4 = p102.A09;
        List list = p102.A0B;
        Function0 function0 = p102.A0D;
        MessengerMetaAiRsysDelegate messengerMetaAiRsysDelegate2 = messengerMetaAiRsysDelegate;
        C208009u4 c208009u4 = new C208009u4(c8rr, c8o7, messengerMetaAiRsysDelegate2, p102, p4a, c22477AmH);
        Integer num = C0RG.A0e;
        C24750yX.A0G(num, 2);
        C54502R8k c54502R8k = new C54502R8k();
        c54502R8k.A00 = c177288Ry;
        c54502R8k.A01 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        boolean z2 = p102.A0H;
        Function0 function02 = p102.A0E;
        C191228zL c191228zL = new C191228zL(p4a, 12);
        C22687Apn c22687Apn = new C22687Apn(22, p102, messengerMetaAiRsysDelegate2, c8o7, c8rr);
        C24750yX.A0G(str2, 1);
        AbstractC93764aE.A0k(2, str3, str4, function0);
        C200759fm c200759fm = new C200759fm();
        c200759fm.A02 = str2;
        c200759fm.A03 = str3;
        c200759fm.A04 = str4;
        c200759fm.A06 = function0;
        c200759fm.A00 = c208009u4;
        c200759fm.A01 = c54502R8k;
        c200759fm.A0A = c22477AmH;
        c200759fm.A07 = c191228zL;
        c200759fm.A09 = c22687Apn;
        c200759fm.A05 = list;
        c200759fm.A0B = z;
        c200759fm.A0C = z2;
        c200759fm.A08 = function02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c28997Dkn.A01 = p102;
        c28997Dkn.A02 = null;
        c28997Dkn.A00 = 2;
        objA0F = c8rr.A0J.DCl(c200759fm, c28997Dkn);
        if (objA0F == c0ay) {
            return c0ay;
        }
        if (objA0F != null) {
            p102.A0F.invoke(objA0F);
        }
        return objA0F;
    }
}
