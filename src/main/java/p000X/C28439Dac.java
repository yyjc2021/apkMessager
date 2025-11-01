package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.nux.AiBotNuxBottomsheetFragment;
import com.facebook.messaging.aibot.nux.AiBotNuxFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.xapp.messaging.aibot.initparams.AudioPromptMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.PhotoPromptMetadata;
import com.facebook.xapp.messaging.aibot.initparams.XmaPreviewMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.Dac, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28439Dac implements InterfaceC30531Og {
    public Context A00;
    public C2ON A01;
    public FbUserSession A02;
    public InterfaceC875145m A03;
    public C2O0 A04;
    public ThreadKey A05;
    public InterfaceC89624Gb A06;
    public C113225St A07;
    public C4H5 A08;
    public HeterogeneousMap A09;
    public InterfaceC90084Ig A0A;

    private final boolean A00(FbUserSession fbUserSession, C34781ei c34781ei, C143036mS c143036mS) {
        if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36324724560844626L)) {
            ThreadKey threadKey = this.A05;
            if (c34781ei.A1T(AbstractC93744aC.A0n(threadKey)) || !c34781ei.A18(fbUserSession)) {
                if (C34781ei.A01().A00() != C0RG.A01) {
                    return true;
                }
                if (!c34781ei.A1T(AbstractC93744aC.A0n(threadKey)) && (C34781ei.A04(fbUserSession) instanceof C5X2) && !C143036mS.A04(c143036mS).A0J()) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean A01(FbUserSession fbUserSession, C34781ei c34781ei, C143036mS c143036mS, boolean z) {
        boolean zA1X;
        if (!this.A05.A13() || C34781ei.A01().A00() != C0RG.A01) {
            return false;
        }
        if (z) {
            C24750yX.A0G(fbUserSession, 0);
            if (!(C34781ei.A04(fbUserSession) instanceof C5X2)) {
                return false;
            }
            zA1X = C143036mS.A04(c143036mS).A0J();
        } else if (c34781ei.A18(fbUserSession) && !c34781ei.A1G(fbUserSession)) {
            zA1X = c143036mS.A0U(this.A00, "AI_STUDIO_ENGAGEMENT_NUX_CONSENT");
        } else {
            if (c34781ei.A18(fbUserSession) && c34781ei.A1G(fbUserSession)) {
                return false;
            }
            C24750yX.A0G(fbUserSession, 0);
            C45401z8 c45401z8A04 = C143036mS.A04(c143036mS);
            zA1X = AbstractC22355AkG.A1X(C45401z8.A03(c45401z8A04), C45401z8.A05(c45401z8A04), "old_ai_chat_nux_accepted");
        }
        return !zA1X;
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata;
        Pio pioA03;
        String str2;
        EnumC52252Pix enumC52252PixA01;
        boolean zA0Q = C24750yX.A0Q(0, interfaceC872644c, str);
        int iHashCode = str.hashCode();
        if (iHashCode != -2096525347) {
            if (iHashCode != -1261602635) {
                if (iHashCode == -1027586847 && str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
                    C27574Cxs c27574Cxs = (C27574Cxs) C272118f.A01(82938);
                    ThreadKey threadKey = this.A05;
                    String strA0n = AbstractC93744aC.A0n(threadKey);
                    Map map = c27574Cxs.A00;
                    if (!map.containsKey(strA0n)) {
                        map.put(strA0n, C18O.A0e());
                    }
                    C34781ei c34781eiA0U = AbstractC22359AkK.A0U();
                    C143036mS c143036mS = (C143036mS) C273318u.A05(this.A00, 82658);
                    FbUserSession fbUserSession = this.A02;
                    if (A00(fbUserSession, c34781eiA0U, c143036mS) || A01(fbUserSession, c34781eiA0U, c143036mS, c34781eiA0U.A1T(AbstractC93744aC.A0n(threadKey))) || (onThreadOpenSendMessageParamsMetadata = (OnThreadOpenSendMessageParamsMetadata) this.A09.A00(OnThreadOpenSendMessageParamsMetadata.A0M)) == null) {
                        return;
                    }
                    String str3 = onThreadOpenSendMessageParamsMetadata.A0G;
                    if (str3 == null && onThreadOpenSendMessageParamsMetadata.A01 == null && onThreadOpenSendMessageParamsMetadata.A02 == null && onThreadOpenSendMessageParamsMetadata.A00 == null) {
                        return;
                    }
                    String str4 = onThreadOpenSendMessageParamsMetadata.A0E;
                    String str5 = onThreadOpenSendMessageParamsMetadata.A0F;
                    if (C24750yX.areEqual(onThreadOpenSendMessageParamsMetadata.A0H, EnumC198429Yx.META_AI_FAB_HINT.toString())) {
                        C113905Vz c113905Vz = new C113905Vz();
                        c113905Vz.A02 = str3;
                        AbstractC22356AkH.A1Q(C28484Dba.A00, c113905Vz, C0RG.A1G, str5);
                        this.A08.ARf(AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A00), null));
                        return;
                    }
                    if (str3 != null && str4 != null && str5 != null && str4.equals(C2OO.SUMMARIZE_INBOX_FNF_MESSAGES.toString())) {
                        C2J8 c2j8 = this.A04.A00;
                        C2ON c2on = C2ON.A0C;
                        C62112rg c62112rgA0A = C18O.A0A(C2J8.A00(c2j8), C18M.A00(481));
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A0F("action_type");
                            C62112rg.A07(c62112rgA0A, "view_name", 50);
                            c62112rgA0A.A5q(c2on, "entry_point");
                            c62112rgA0A.A7f("selected_item", "summarize_message");
                            c62112rgA0A.Beo();
                        }
                        C0X0 c0x0BjJ = this.A0A.BjJ();
                        if (c0x0BjJ != null) {
                            C113905Vz c113905Vz2 = new C113905Vz();
                            c113905Vz2.A02 = str3;
                            AbstractC22356AkH.A1Q(C28484Dba.A00, c113905Vz2, C0RG.A15, str5);
                            ((CWZ) AbstractC29061Hl.A06(this.A02, 82906)).A00(this.A00, c0x0BjJ, this.A01, this.A05, c113905Vz2, AbstractC22352AkD.A0v(this.A08, 30));
                            return;
                        }
                    }
                    GenAIPromptContextMetadata genAIPromptContextMetadata = new GenAIPromptContextMetadata(onThreadOpenSendMessageParamsMetadata.A03, onThreadOpenSendMessageParamsMetadata.A04, onThreadOpenSendMessageParamsMetadata.A09, onThreadOpenSendMessageParamsMetadata.A05, onThreadOpenSendMessageParamsMetadata.A06, onThreadOpenSendMessageParamsMetadata.A07, onThreadOpenSendMessageParamsMetadata.A0A, onThreadOpenSendMessageParamsMetadata.A08, onThreadOpenSendMessageParamsMetadata.A0I, onThreadOpenSendMessageParamsMetadata.A0J, onThreadOpenSendMessageParamsMetadata.A0L, onThreadOpenSendMessageParamsMetadata.A0K);
                    String str6 = onThreadOpenSendMessageParamsMetadata.A0D;
                    C186368ps c186368ps = str6 != null ? new C186368ps(str6, 0) : null;
                    if (str3 != null) {
                        C4H5 c4h5 = this.A08;
                        C113905Vz c113905Vz3 = new C113905Vz();
                        c113905Vz3.A02 = str3;
                        c113905Vz3.A01(C28486Dbc.A00, genAIPromptContextMetadata);
                        c4h5.ARf(AbstractC22362AkN.A0p(C5W9.A00, c186368ps, c113905Vz3));
                    }
                    PhotoPromptMetadata photoPromptMetadata = onThreadOpenSendMessageParamsMetadata.A01;
                    if (photoPromptMetadata != null) {
                        C4H5 c4h52 = this.A08;
                        C118365ha c118365ha = new C118365ha();
                        Photo photo = photoPromptMetadata.A00;
                        C24750yX.A0G(photo, 0);
                        c118365ha.A00 = ImmutableList.m411of((Object) photo);
                        c118365ha.A01(C28486Dbc.A00, genAIPromptContextMetadata);
                        c4h52.ARf(AbstractC22362AkN.A0p(C5W9.A00, c186368ps, c118365ha));
                    }
                    XmaPreviewMetadata xmaPreviewMetadata = onThreadOpenSendMessageParamsMetadata.A02;
                    if (xmaPreviewMetadata != null) {
                        C4H5 c4h53 = this.A08;
                        C113905Vz c113905Vz4 = new C113905Vz();
                        c113905Vz4.A02 = xmaPreviewMetadata.A00;
                        c113905Vz4.A01(C28486Dbc.A00, genAIPromptContextMetadata);
                        c4h53.ARf(AbstractC22362AkN.A0p(C5W9.A00, c186368ps, c113905Vz4));
                    }
                    AudioPromptMetadata audioPromptMetadata = onThreadOpenSendMessageParamsMetadata.A00;
                    if (audioPromptMetadata != null) {
                        C4H5 c4h54 = this.A08;
                        C130836Dn c130836Dn = new C130836Dn();
                        Uri uri = audioPromptMetadata.A01;
                        C24750yX.A0G(uri, 0);
                        c130836Dn.A01 = uri;
                        c130836Dn.A00 = audioPromptMetadata.A00;
                        c130836Dn.A02 = audioPromptMetadata.A02;
                        c130836Dn.A01(C28486Dbc.A00, genAIPromptContextMetadata);
                        c4h54.ARf(AbstractC22362AkN.A0p(C5W9.A00, c186368ps, c130836Dn));
                    }
                    String str7 = onThreadOpenSendMessageParamsMetadata.A0C;
                    if (str7 == null || (pioA03 = AbstractC53952Qjk.A03(str7)) == null || (str2 = onThreadOpenSendMessageParamsMetadata.A0B) == null || (enumC52252PixA01 = AbstractC53952Qjk.A01(str2)) == null) {
                        return;
                    }
                    C113225St c113225St = this.A07;
                    EnumC26019CNt enumC26019CNt = EnumC26019CNt.THREADVIEW;
                    C24750yX.A0G(fbUserSession, 0);
                    C113225St.A00(enumC52252PixA01, pioA03, null, EnumC40070Izk.A0C, enumC26019CNt, null, threadKey, c113225St, null);
                    return;
                }
            } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy")) {
                ((C27574Cxs) C272118f.A01(82938)).A00.remove(AbstractC93744aC.A0n(this.A05));
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnStart")) {
            C34781ei c34781eiA0U2 = AbstractC22359AkK.A0U();
            C273418w c273418wA01 = C273318u.A01(this.A00, 82658);
            if (c34781eiA0U2.A1T(AbstractC93744aC.A0n(this.A05))) {
                return;
            }
            FbUserSession fbUserSession2 = this.A02;
            if (C34781ei.A0Y(fbUserSession2)) {
                return;
            }
            C0M4 c0m4 = c273418wA01.A00;
            if (A00(fbUserSession2, c34781eiA0U2, (C143036mS) c0m4.get())) {
                AbstractC22358AkJ.A0H().post(new RunnableC28575Dd3(this));
                return;
            }
            if (A01(fbUserSession2, c34781eiA0U2, (C143036mS) c0m4.get(), false)) {
                c0m4.get();
                FbUserSession fbUserSession3 = this.A02;
                if (c34781eiA0U2.A18(fbUserSession3)) {
                    C27641CzB c27641CzB = (C27641CzB) AbstractC272018e.A05(82525);
                    C0X0 c0x0BjJ2 = this.A0A.BjJ();
                    if (c0x0BjJ2 != null) {
                        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                        AbstractC26273Cai.A00(c0x0BjJ2, C2ON.A01, this.A03, new AiBotNuxBottomsheetFragment(), CKV.A0E, this.A05, c27641CzB.A00(fbUserSession3), "AI_STUDIO_ENGAGEMENT_NUX_CONSENT", C29676DwV.A00(this, c27641CzB, 26), C22782ArZ.A01(this, 17), zA0Q, c27641CzB.A03(fbUserSession3), zA0Q);
                        return;
                    }
                    return;
                }
                InterfaceC875145m interfaceC875145m = this.A03;
                CKV ckv = CKV.A03;
                C2ON c2on2 = C2ON.A01;
                C22782ArZ c22782ArZA01 = C22782ArZ.A01(this, 18);
                ThreadKey threadKey2 = this.A05;
                AiBotNuxFragment aiBotNuxFragment = new AiBotNuxFragment();
                C24750yX.A0H(fbUserSession3, 0, interfaceC875145m);
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putBoolean("AiBotNuxFragment.finish_activity_on_picker_close", zA0Q);
                bundleA0G.putBoolean("AiBotNuxFragment.skip_bot_picker", zA0Q);
                bundleA0G.putSerializable("AiBotNuxFragment.query_surface", ckv);
                bundleA0G.putSerializable("AiBotNuxFragment.entry_point", c2on2);
                if (threadKey2 != null) {
                    bundleA0G.putParcelable("AiBotNuxFragment.thread_key", threadKey2);
                }
                aiBotNuxFragment.setArguments(bundleA0G);
                aiBotNuxFragment.A04 = c22782ArZA01;
                AbstractC22352AkD.A19(aiBotNuxFragment, interfaceC875145m, "AiBotNuxFragment");
                return;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
