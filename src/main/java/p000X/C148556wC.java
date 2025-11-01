package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.sdk.mca.MailboxSDK$MediaSendOptions;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.composer.send.metadata.AiBotMessageQPLLogMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.SubsequentSendMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.collect.ImmutableList;
import java.io.File;
import java.util.List;
import org.json.JSONException;

/* renamed from: X.6wC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C148556wC implements InterfaceC164347m0 {
    public final C273418w A01;
    public final C141616ju A07;
    public final InterfaceC36410HRk A08;
    public final HeterogeneousMap A09;
    public final Context A0A;
    public final FbUserSession A0B;
    public final C148536wA A0C;
    public final C273418w A06 = C273518x.A00(32774);
    public final C273418w A02 = C273518x.A00(68564);
    public final C273418w A00 = C273318u.A00(68563);
    public final C273418w A05 = C273318u.A00(66144);
    public final C273418w A04 = C273318u.A00(82002);
    public final C273418w A03 = C273318u.A00(83241);

    public C148556wC(Context context, FbUserSession fbUserSession, C141616ju c141616ju, C148536wA c148536wA, InterfaceC36410HRk interfaceC36410HRk, HeterogeneousMap heterogeneousMap) {
        this.A0A = context;
        this.A09 = heterogeneousMap;
        this.A07 = c141616ju;
        this.A08 = interfaceC36410HRk;
        this.A0B = fbUserSession;
        this.A0C = c148536wA;
        this.A01 = C273318u.A01(context, 98413);
    }

    @Override // p000X.InterfaceC164347m0
    public String Azg() {
        return "SdkAudioMessageSendBinder";
    }

    @Override // p000X.InterfaceC164347m0
    public boolean BVN(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        return interfaceC164647mX instanceof C6BT;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b7  */
    @Override // p000X.InterfaceC164347m0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CvH(final FbUserSession fbUserSession, final ThreadKey threadKey, final C51R c51r, final InterfaceC164647mX interfaceC164647mX, String str, String str2, boolean z) throws JSONException {
        long jA00;
        String strJoin;
        boolean zA13;
        ImmutableList immutableList;
        String str3;
        String str4;
        Long lA0g;
        Long lA0g2;
        C24750yX.A0G(threadKey, 0);
        C24750yX.A0G(interfaceC164647mX, 1);
        C24750yX.A0G(fbUserSession, 3);
        C148536wA c148536wA = this.A0C;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
        String str5 = abstractC187088rA.A09;
        String str6 = abstractC187088rA.A0A;
        if (str6 == null || (lA0g2 = AbstractC18180ln.A0g(str6)) == null) {
            C273418w.A0G(this.A06);
            jA00 = AbstractC09130Jc.A00();
        } else {
            jA00 = lA0g2.longValue();
        }
        Long lValueOf = Long.valueOf(jA00);
        if (str5 != null) {
            c148536wA.A01.A02(c148536wA.A00, threadKey, lValueOf, str5, false);
        }
        if (str6 != null) {
            int iHashCode = str6.hashCode();
            InterfaceC36410HRk interfaceC36410HRk = this.A08;
            if (interfaceC36410HRk != null) {
                AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_START", iHashCode);
            }
        }
        if (!(interfaceC164647mX instanceof C6BT)) {
            throw AbstractC93744aC.A0V();
        }
        Integer numValueOf = null;
        C6BT c6bt = (C6BT) interfaceC164647mX;
        if (c6bt != null) {
            String path = c6bt.A01.getPath();
            if (path == null) {
                path = "";
            }
            if (path.length() == 0) {
                str3 = c6bt.A0A;
                str4 = "file_path_empty";
            } else {
                if (new File(path).exists()) {
                    String str7 = path.endsWith(".ogg") ? "audio/opus" : "audio/mpeg";
                    WaveformData waveformData = c6bt.A02;
                    if (waveformData == null || (immutableList = waveformData.A01) == null) {
                        strJoin = null;
                        if (waveformData != null) {
                        }
                        C24750yX.A0G(this.A00.A00.get(), 0);
                        LoggingOption loggingOptionA00 = C112735Qb.A00(null, c51r == null ? Integer.valueOf(c51r.f380id) : null, Integer.valueOf(c148536wA.A01.A00(threadKey, false)), lValueOf, null, str5, str2, str);
                        final C03G c03g = new C03G();
                        zA13 = threadKey.A13();
                        if (zA13) {
                            c03g.element = C18O.A0e();
                        }
                        String strA00 = ((C5W4) this.A01.A00.get()).A00(fbUserSession, threadKey, this.A09, interfaceC164647mX, (String) c03g.element, null);
                        final EnumC198429Yx enumC198429YxA01 = C81T.A01(interfaceC164647mX, zA13);
                        C877146l c877146l = (C877146l) AbstractC29061Hl.A04(this.A0A, fbUserSession, 65701);
                        String strA01 = ((C112785Qg) this.A02.A00.get()).A01(threadKey);
                        Long lValueOf2 = Long.valueOf(c6bt.A00);
                        boolean z2 = abstractC187088rA.B09(C1520279j.A00) != null;
                        MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions = new MailboxSDK$MediaSendOptions();
                        mailboxSDK$MediaSendOptions.shouldTranscode = false;
                        mailboxSDK$MediaSendOptions.sendByServer = true;
                        mailboxSDK$MediaSendOptions.shouldDedupe = false;
                        mailboxSDK$MediaSendOptions.useFilePathUpload = false;
                        mailboxSDK$MediaSendOptions.ephemeralMediaViewMode = null;
                        mailboxSDK$MediaSendOptions.performActionAsPage = Boolean.valueOf(z2);
                        c877146l.A0P(loggingOptionA00, mailboxSDK$MediaSendOptions, C81I.A00.A00(interfaceC164647mX), lValueOf2, numValueOf, Long.valueOf(Long.parseLong(((FbUserSessionImpl) fbUserSession).A02)), strA01, null, path, str7, strJoin, strA00).A00(new MailboxCallback() { // from class: X.8tO
                            /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
                            @Override // com.facebook.msys.mca.MailboxCallback
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                                boolean z3;
                                C32642FTc c32642FTc = (C32642FTc) obj;
                                C24750yX.A0G(c32642FTc, 0);
                                AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
                                String str8 = abstractC187088rA2.A0A;
                                if (str8 != null) {
                                    int iHashCode2 = str8.hashCode();
                                    C148556wC c148556wC = this;
                                    InterfaceC36410HRk interfaceC36410HRk2 = c148556wC.A08;
                                    if (interfaceC36410HRk2 != null) {
                                        AbstractC113835Vp.A00(interfaceC36410HRk2, "SEND_MESSAGE_API_END", iHashCode2);
                                    }
                                    C273418w.A0G(c148556wC.A04);
                                    SubsequentSendMetadata subsequentSendMetadata = (SubsequentSendMetadata) abstractC187088rA2.B09(C81B.A00);
                                    if (subsequentSendMetadata != null) {
                                        z3 = subsequentSendMetadata.A00;
                                    }
                                    AiBotMessageQPLLogMetadata aiBotMessageQPLLogMetadata = (AiBotMessageQPLLogMetadata) abstractC187088rA2.B09(C81C.A00);
                                    boolean z4 = aiBotMessageQPLLogMetadata != null ? aiBotMessageQPLLogMetadata.A00 : false;
                                    C141616ju c141616ju = c148556wC.A07;
                                    if (c141616ju != null) {
                                        List list = c32642FTc.A00;
                                        String strValueOf = String.valueOf(list != null ? AbstractC12100Xa.A0V(list) : null);
                                        String strA002 = C81U.A00(C0RG.A0N);
                                        ThreadKey threadKey2 = threadKey;
                                        C51R c51r2 = c51r;
                                        String strName = c51r2 != null ? c51r2.name() : null;
                                        AbstractC165607oQ.A0I(c148556wC.A05).get();
                                        c141616ju.A07(threadKey2, strValueOf, null, strA002, strName, (String) c03g.element, String.valueOf(enumC198429YxA01), false, z3, z4);
                                    }
                                }
                            }
                        });
                        return;
                    }
                    strJoin = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, immutableList);
                    C24750yX.A0C(strJoin);
                    numValueOf = Integer.valueOf(waveformData.A00);
                    C24750yX.A0G(this.A00.A00.get(), 0);
                    LoggingOption loggingOptionA002 = C112735Qb.A00(null, c51r == null ? Integer.valueOf(c51r.f380id) : null, Integer.valueOf(c148536wA.A01.A00(threadKey, false)), lValueOf, null, str5, str2, str);
                    final C03G c03g2 = new C03G();
                    zA13 = threadKey.A13();
                    if (zA13) {
                    }
                    String strA002 = ((C5W4) this.A01.A00.get()).A00(fbUserSession, threadKey, this.A09, interfaceC164647mX, (String) c03g2.element, null);
                    final EnumC198429Yx enumC198429YxA012 = C81T.A01(interfaceC164647mX, zA13);
                    C877146l c877146l2 = (C877146l) AbstractC29061Hl.A04(this.A0A, fbUserSession, 65701);
                    String strA012 = ((C112785Qg) this.A02.A00.get()).A01(threadKey);
                    Long lValueOf22 = Long.valueOf(c6bt.A00);
                    if (abstractC187088rA.B09(C1520279j.A00) != null) {
                    }
                    MailboxSDK$MediaSendOptions mailboxSDK$MediaSendOptions2 = new MailboxSDK$MediaSendOptions();
                    mailboxSDK$MediaSendOptions2.shouldTranscode = false;
                    mailboxSDK$MediaSendOptions2.sendByServer = true;
                    mailboxSDK$MediaSendOptions2.shouldDedupe = false;
                    mailboxSDK$MediaSendOptions2.useFilePathUpload = false;
                    mailboxSDK$MediaSendOptions2.ephemeralMediaViewMode = null;
                    mailboxSDK$MediaSendOptions2.performActionAsPage = Boolean.valueOf(z2);
                    c877146l2.A0P(loggingOptionA002, mailboxSDK$MediaSendOptions2, C81I.A00.A00(interfaceC164647mX), lValueOf22, numValueOf, Long.valueOf(Long.parseLong(((FbUserSessionImpl) fbUserSession).A02)), strA012, null, path, str7, strJoin, strA002).A00(new MailboxCallback() { // from class: X.8tO
                        /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
                        @Override // com.facebook.msys.mca.MailboxCallback
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
                            boolean z3;
                            C32642FTc c32642FTc = (C32642FTc) obj;
                            C24750yX.A0G(c32642FTc, 0);
                            AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
                            String str8 = abstractC187088rA2.A0A;
                            if (str8 != null) {
                                int iHashCode2 = str8.hashCode();
                                C148556wC c148556wC = this;
                                InterfaceC36410HRk interfaceC36410HRk2 = c148556wC.A08;
                                if (interfaceC36410HRk2 != null) {
                                    AbstractC113835Vp.A00(interfaceC36410HRk2, "SEND_MESSAGE_API_END", iHashCode2);
                                }
                                C273418w.A0G(c148556wC.A04);
                                SubsequentSendMetadata subsequentSendMetadata = (SubsequentSendMetadata) abstractC187088rA2.B09(C81B.A00);
                                if (subsequentSendMetadata != null) {
                                    z3 = subsequentSendMetadata.A00;
                                }
                                AiBotMessageQPLLogMetadata aiBotMessageQPLLogMetadata = (AiBotMessageQPLLogMetadata) abstractC187088rA2.B09(C81C.A00);
                                boolean z4 = aiBotMessageQPLLogMetadata != null ? aiBotMessageQPLLogMetadata.A00 : false;
                                C141616ju c141616ju = c148556wC.A07;
                                if (c141616ju != null) {
                                    List list = c32642FTc.A00;
                                    String strValueOf = String.valueOf(list != null ? AbstractC12100Xa.A0V(list) : null);
                                    String strA0022 = C81U.A00(C0RG.A0N);
                                    ThreadKey threadKey2 = threadKey;
                                    C51R c51r2 = c51r;
                                    String strName = c51r2 != null ? c51r2.name() : null;
                                    AbstractC165607oQ.A0I(c148556wC.A05).get();
                                    c141616ju.A07(threadKey2, strValueOf, null, strA0022, strName, (String) c03g2.element, String.valueOf(enumC198429YxA012), false, z3, z4);
                                }
                            }
                        }
                    });
                    return;
                }
                str3 = c6bt.A0A;
                str4 = "file_does_not_exist";
            }
            if (!ThreadKey.A0Y(threadKey) || !C18N.A1X(C1CO.A08(), 36324909244307448L) || str3 == null || (lA0g = AbstractC18180ln.A0g(str3)) == null) {
                return;
            }
            C273418w.A0G(this.A03);
            PlatformLogger.platformEventStructuredLoggerFBNEndS2SFlowWithErrorForMedia(lA0g.longValue(), 0, str4, null, 0);
        }
    }
}
