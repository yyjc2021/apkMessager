package p000X;

import android.content.Context;
import android.net.Uri;
import android.util.ArrayMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.privacy.zone.policy.ZonePolicy;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.tigon.iface.TigonServiceHolder;
import com.facebook.xapp.messaging.audio.voicetranscription.event.OnRequestVoiceTranscriptionText;
import com.facebook.xapp.messaging.audio.voicetranscription.event.VoiceTranscriptionMessageActionLoggingEvent;
import com.google.common.util.concurrent.ListenableFuture;
import com.meta.cal.AudioComponent;
import com.meta.cal.AudioComponentState;
import com.meta.cal.AudioSession;
import com.meta.cal.AudioSessionFactory;
import com.meta.cal.AudioSessionInfo;
import com.meta.cal.AudioSessionResult;
import com.meta.cal.CaptionCallback;
import com.meta.cal.CaptionConfig;
import com.meta.cal.CaptionServerEndpoint;
import com.meta.cal.IoConfig;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.825 */
/* loaded from: classes5.dex */
public final class AnonymousClass825 implements InterfaceC30531Og {
    public ListenableFuture A00;
    public AudioSessionFactory A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C6BA A09;
    public final C4H5 A0A;
    public final Map A0B;
    public final Context A0C;
    public final ThreadKey A0D;
    public final C137926d9 A0E;

    public AnonymousClass825(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C4H5 c4h5) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(threadKey, 2);
        C24750yX.A0G(context, 3);
        C24750yX.A0G(c4h5, 4);
        this.A02 = fbUserSession;
        this.A0D = threadKey;
        this.A0C = context;
        this.A0A = c4h5;
        this.A06 = C273518x.A00(16414);
        this.A03 = C273518x.A00(67198);
        this.A05 = C273518x.A00(68574);
        this.A0E = new C137926d9(threadKey.A15());
        C6BA c6ba = C6BA.A01;
        C24750yX.A0D(c6ba);
        this.A09 = c6ba;
        this.A0B = new LinkedHashMap();
        this.A04 = C273518x.A00(49160);
        this.A08 = C273518x.A00(67598);
        this.A07 = C273318u.A00(69095);
        C20050pB.loadLibrary("cal");
    }

    public static final void A00(final Uri uri, final AnonymousClass825 anonymousClass825, final C6BT c6bt) {
        AudioSession audioSessionCreateSession;
        if (anonymousClass825.A01 == null) {
            AudioComponentState audioComponentStateCreateDisabledState = AudioComponentState.CppProxy.createDisabledState();
            audioComponentStateCreateDisabledState.setEnabled(AudioComponent.CAPTIONS, true);
            C273418w c273418w = anonymousClass825.A08;
            C21074A1k c21074A1k = (C21074A1k) C273418w.A0D(c273418w);
            String str = c6bt.A08;
            Integer numA00 = C21074A1k.A00(c21074A1k, str);
            if (numA00 != null) {
                C273418w.A0C(c21074A1k.A00).markerPoint(689574854, numA00.intValue(), "create_session_factory");
            }
            AudioSessionFactory audioSessionFactoryCreateSessionFactory = AudioSessionFactory.CppProxy.createSessionFactory();
            audioSessionFactoryCreateSessionFactory.setComponentState(audioComponentStateCreateDisabledState);
            C21074A1k c21074A1k2 = (C21074A1k) C273418w.A0D(c273418w);
            FbUserSession fbUserSession = anonymousClass825.A02;
            Integer numA002 = C21074A1k.A00(c21074A1k2, str);
            if (numA002 != null) {
                C273418w.A0C(c21074A1k2.A00).markerPoint(689574854, numA002.intValue(), "set_caption_config");
            }
            String str2 = C1CL.A02(fbUserSession).mAuthToken;
            CaptionServerEndpoint captionServerEndpoint = CaptionServerEndpoint.FACEBOOK;
            C273418w.A0G(anonymousClass825.A07);
            audioSessionFactoryCreateSessionFactory.setCaptionConfig(new CaptionConfig(str2, (byte) 0, false, false, false, true, captionServerEndpoint, C18O.A0k(C1CO.A03(), 72904071962820954L)));
            C21074A1k c21074A1k3 = (C21074A1k) C273418w.A0D(c273418w);
            Integer numA003 = C21074A1k.A00(c21074A1k3, str);
            if (numA003 != null) {
                C273418w.A0C(c21074A1k3.A00).markerPoint(689574854, numA003.intValue(), "set_tigon_service");
            }
            audioSessionFactoryCreateSessionFactory.setTigonService((TigonServiceHolder) C273418w.A0D(anonymousClass825.A04));
            C21074A1k c21074A1k4 = (C21074A1k) C273418w.A0D(c273418w);
            Integer numA004 = C21074A1k.A00(c21074A1k4, str);
            if (numA004 != null) {
                C273418w.A0C(c21074A1k4.A00).markerPoint(689574854, numA004.intValue(), "preload_dependencies");
            }
            audioSessionFactoryCreateSessionFactory.preloadDependencies();
            anonymousClass825.A01 = audioSessionFactoryCreateSessionFactory;
        }
        CaptionCallback captionCallback = new CaptionCallback() { // from class: X.9Xn
            /* JADX WARN: Removed duplicated region for block: B:33:0x013e  */
            @Override // com.meta.cal.CaptionCallback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void onCompleteText(String str3, AudioSessionInfo audioSessionInfo) throws NumberFormatException {
                Integer numA005;
                EnumC198419Yw enumC198419Yw;
                String str4;
                String str5;
                C24750yX.A0G(audioSessionInfo, 1);
                AnonymousClass825 anonymousClass8252 = anonymousClass825;
                C273418w c273418w2 = anonymousClass8252.A08;
                C21074A1k c21074A1k5 = (C21074A1k) C273418w.A0D(c273418w2);
                C6BT c6bt2 = c6bt;
                String str6 = c6bt2.A08;
                Integer numA006 = C21074A1k.A00(c21074A1k5, str6);
                if (numA006 != null) {
                    C273418w.A0C(c21074A1k5.A00).markerPoint(689574854, numA006.intValue(), "on_complete_text");
                }
                File file = new File(String.valueOf(uri.getPath()));
                String strValueOf = file.exists() ? String.valueOf(AbstractC93734aB.A07(file.length())) : "-1";
                Double d = audioSessionInfo.confidenceScoreLogP;
                double dDoubleValue = d != null ? d.doubleValue() : -1.0d;
                ((C21074A1k) C273418w.A0D(c273418w2)).A01(str6, "file_size_kb", strValueOf);
                C21074A1k c21074A1k6 = (C21074A1k) C273418w.A0D(c273418w2);
                String strValueOf2 = String.valueOf(dDoubleValue);
                String strA00 = AbstractC44809L6o.A00(377);
                c21074A1k6.A01(str6, strA00, strValueOf2);
                ((C21074A1k) C273418w.A0D(c273418w2)).A01(str6, "language", audioSessionInfo.languageId);
                ArrayMap arrayMap = new ArrayMap();
                arrayMap.put("file_size_kb", strValueOf);
                arrayMap.put(AnonymousClass000.A00(StringTreeSet.OFFSET_BASE_ENCODING), String.valueOf(c6bt2.A00));
                arrayMap.put(strA00, strValueOf2);
                arrayMap.put("language", audioSessionInfo.languageId);
                C0M4 c0m4 = anonymousClass8252.A07.A00;
                if (C18N.A1X(C1CO.A04(c0m4), 72341122009340450L)) {
                    String str7 = audioSessionInfo.shortwaveId;
                    String str8 = str7 != null ? str7 : "-1";
                    String strA002 = AbstractC50862Ofx.A00(288);
                    arrayMap.put(strA002, str8);
                    ((C21074A1k) C273418w.A0D(c273418w2)).A01(str6, strA002, str8);
                }
                String str9 = audioSessionInfo.error;
                AudioSessionResult audioSessionResult = audioSessionInfo.result;
                if (audioSessionResult == null) {
                    C21074A1k c21074A1k7 = (C21074A1k) C273418w.A0D(c273418w2);
                    numA005 = C21074A1k.A00(c21074A1k7, str6);
                    if (numA005 != null) {
                        C273418w.A0C(c21074A1k7.A00).markerPoint(689574854, numA005.intValue(), "transcription_error");
                    }
                    enumC198419Yw = EnumC198419Yw.ERROR;
                    str4 = null;
                    str5 = audioSessionInfo.error;
                    AnonymousClass825.A01(enumC198419Yw, anonymousClass8252, c6bt2, str4, str5, false);
                } else {
                    int iOrdinal = audioSessionResult.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal == 1) {
                            C21074A1k c21074A1k8 = (C21074A1k) C273418w.A0D(c273418w2);
                            Integer numA007 = C21074A1k.A00(c21074A1k8, str6);
                            if (numA007 != null) {
                                C273418w.A0C(c21074A1k8.A00).markerPoint(689574854, numA007.intValue(), "transcription_error");
                            }
                            str9 = "Unsupported language";
                            AnonymousClass825.A01(EnumC198419Yw.UNSUPPORTED_LANGUAGE, anonymousClass8252, c6bt2, null, "Unsupported language", false);
                        }
                        C21074A1k c21074A1k72 = (C21074A1k) C273418w.A0D(c273418w2);
                        numA005 = C21074A1k.A00(c21074A1k72, str6);
                        if (numA005 != null) {
                        }
                        enumC198419Yw = EnumC198419Yw.ERROR;
                        str4 = null;
                        str5 = audioSessionInfo.error;
                        AnonymousClass825.A01(enumC198419Yw, anonymousClass8252, c6bt2, str4, str5, false);
                    } else {
                        C21074A1k c21074A1k9 = (C21074A1k) C273418w.A0D(c273418w2);
                        Integer numA008 = C21074A1k.A00(c21074A1k9, str6);
                        if (numA008 != null) {
                            C273418w.A0C(c21074A1k9.A00).markerPoint(689574854, numA008.intValue(), "transcription_complete");
                        }
                        enumC198419Yw = EnumC198419Yw.SUCCESS;
                        str5 = null;
                        str4 = str3;
                        AnonymousClass825.A01(enumC198419Yw, anonymousClass8252, c6bt2, str4, str5, false);
                    }
                }
                if (C18N.A1X(C1CO.A04(c0m4), 72341122009143839L)) {
                    C4H5 c4h5 = anonymousClass8252.A0A;
                    Integer num = C0RG.A0C;
                    C24750yX.A0G(num, 0);
                    VoiceTranscriptionMessageActionLoggingEvent voiceTranscriptionMessageActionLoggingEvent = new VoiceTranscriptionMessageActionLoggingEvent();
                    voiceTranscriptionMessageActionLoggingEvent.A00 = num;
                    voiceTranscriptionMessageActionLoggingEvent.A01 = str9;
                    voiceTranscriptionMessageActionLoggingEvent.A02 = arrayMap;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c4h5.ARf(voiceTranscriptionMessageActionLoggingEvent);
                }
                anonymousClass8252.A0B.remove(this);
            }

            @Override // com.meta.cal.CaptionCallback
            public void onTentativeTextFragment(String str3) {
            }

            @Override // com.meta.cal.CaptionCallback
            public void onTextFragment(String str3) {
            }
        };
        C273418w c273418w2 = anonymousClass825.A08;
        C21074A1k c21074A1k5 = (C21074A1k) C273418w.A0D(c273418w2);
        String str3 = c6bt.A08;
        Integer numA005 = C21074A1k.A00(c21074A1k5, str3);
        if (numA005 != null) {
            C273418w.A0C(c21074A1k5.A00).markerPoint(689574854, numA005.intValue(), "register_caption_callback");
        }
        AudioSessionFactory audioSessionFactory = anonymousClass825.A01;
        if (audioSessionFactory != null) {
            audioSessionFactory.registerCaptionCallback(captionCallback);
        }
        C21074A1k c21074A1k6 = (C21074A1k) C273418w.A0D(c273418w2);
        Integer numA006 = C21074A1k.A00(c21074A1k6, str3);
        if (numA006 != null) {
            C273418w.A0C(c21074A1k6.A00).markerPoint(689574854, numA006.intValue(), "create_session");
        }
        AudioSessionFactory audioSessionFactory2 = anonymousClass825.A01;
        if (audioSessionFactory2 == null || (audioSessionCreateSession = audioSessionFactory2.createSession(new IoConfig(16000, (byte) 1))) == null) {
            return;
        }
        C21074A1k c21074A1k7 = (C21074A1k) C273418w.A0D(c273418w2);
        Integer numA007 = C21074A1k.A00(c21074A1k7, str3);
        if (numA007 != null) {
            C273418w.A0C(c21074A1k7.A00).markerPoint(689574854, numA007.intValue(), "submit_audio_file_for_processing");
        }
        audioSessionCreateSession.submitAudioFileForProcessing(String.valueOf(uri.getPath()));
        audioSessionCreateSession.complete();
        anonymousClass825.A0B.put(captionCallback, audioSessionCreateSession);
    }

    public static final void A01(EnumC198419Yw enumC198419Yw, AnonymousClass825 anonymousClass825, C6BT c6bt, String str, String str2, boolean z) throws NumberFormatException {
        boolean z2;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA04;
        MailboxCallback c59024Tgv;
        C21074A1k c21074A1k;
        int iIntValue;
        int i;
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        short s;
        Integer numA00;
        C9T0 c9t0 = (C9T0) AbstractC29061Hl.A06(anonymousClass825.A02, 66937);
        boolean zA15 = anonymousClass825.A0D.A15();
        String str3 = c6bt.A08;
        if (zA15) {
            long j = Long.parseLong(str3);
            String strName = enumC198419Yw.name();
            C273418w.A0G(anonymousClass825.A05);
            PrivacyContext privacyContextNewPrivacyContextNative = PrivacyContextCoding.newPrivacyContextNative(null, "AdvancedCrypto", "195771409088126");
            C24750yX.A0C(privacyContextNewPrivacyContextNative);
            z2 = false;
            interfaceExecutorC879147rARm = c9t0.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            c59024Tgv = new C59023Tgu(c9t0, mailboxFutureImplA04, privacyContextNewPrivacyContextNative, str, strName, j);
        } else {
            String strName2 = enumC198419Yw.name();
            PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(anonymousClass825.A05)).A00("195771409088126");
            z2 = false;
            interfaceExecutorC879147rARm = c9t0.mMailboxApiHandleMetaProvider.ARm(0);
            mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            c59024Tgv = new C59024Tgv(c9t0, mailboxFutureImplA04, privacyContextA00, str3, str, strName2);
        }
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, c59024Tgv, z2);
        int iOrdinal = enumC198419Yw.ordinal();
        if (iOrdinal == 3) {
            c21074A1k = (C21074A1k) C273418w.A0D(anonymousClass825.A08);
            Integer numA002 = C21074A1k.A00(c21074A1k, str3);
            if (numA002 == null) {
                return;
            }
            iIntValue = numA002.intValue();
            i = 689574854;
            quickPerformanceLoggerA0C = C273418w.A0C(c21074A1k.A00);
            s = 2;
        } else {
            if (iOrdinal != 4 || (numA00 = C21074A1k.A00((c21074A1k = (C21074A1k) C273418w.A0D(anonymousClass825.A08)), str3)) == null) {
                return;
            }
            iIntValue = numA00.intValue();
            i = 689574854;
            C273418w.A0C(c21074A1k.A00).markerAnnotate(689574854, iIntValue, "error_message", str2);
            quickPerformanceLoggerA0C = C273418w.A0C(c21074A1k.A00);
            s = 3;
            if (z) {
                s = 87;
            }
        }
        quickPerformanceLoggerA0C.markerEnd(i, iIntValue, s);
        C07260Aa.A02(c21074A1k.A01).remove(str3);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) throws NumberFormatException {
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.audio.voicetranscription.event.OnRequestVoiceTranscriptionText")) {
            if (!str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
                throw C18P.A0c(str);
            }
            this.A0B.clear();
            this.A00 = null;
            return;
        }
        OnRequestVoiceTranscriptionText onRequestVoiceTranscriptionText = (OnRequestVoiceTranscriptionText) interfaceC872644c;
        C24750yX.A0G(onRequestVoiceTranscriptionText, 0);
        C6BT c6bt = onRequestVoiceTranscriptionText.A00;
        C273418w c273418w = this.A08;
        C21074A1k c21074A1k = (C21074A1k) C273418w.A0D(c273418w);
        String str2 = c6bt.A08;
        Integer numA00 = C21074A1k.A00(c21074A1k, str2);
        if (numA00 != null) {
            C273418w.A0C(c21074A1k.A00).markerPoint(689574854, numA00.intValue(), "transcription_loading");
        }
        A01(EnumC198419Yw.TRANSCRIBING, this, c6bt, null, null, false);
        ((C21074A1k) C273418w.A0D(c273418w)).A01(str2, AnonymousClass000.A00(StringTreeSet.OFFSET_BASE_ENCODING), String.valueOf(c6bt.A00));
        C21074A1k c21074A1k2 = (C21074A1k) C273418w.A0D(c273418w);
        Integer numA002 = C21074A1k.A00(c21074A1k2, str2);
        if (numA002 != null) {
            C273418w.A0C(c21074A1k2.A00).markerPoint(689574854, numA002.intValue(), "download_audio_file");
        }
        String strA03 = C24750yX.A03(c6bt.A01);
        AbstractC130916Dv.A00(new C187968ss(this, c6bt, strA03, 0), ZonePolicy.A0F);
    }
}
