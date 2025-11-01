package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.aibot.plugins.core.imagine.composerentrypoint.button.ImagineComposerEntryPoint;
import com.facebook.messaging.aibot.plugins.core.imagine.composerentrypoint.overflow.ImagineComposerOverflowEntryPoint;
import com.facebook.messaging.aibot.plugins.core.promptsheet.composerentrypoint.MetaAIPromptSheetComposerEntryPointImpl;
import com.facebook.messaging.audio.plugins.voiceclip.composerentrypoint.VoiceClipComposerEntryPointImplementation;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.mccoreevents.plugins.composerentrypoint.MessengerCoreEventsCreationComposerEntryPointImpl;
import com.facebook.messaging.composer.ComposerKeyboardManager;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.composer.avatar.plugins.stickersuggestions.entrypoint.StickerSuggestionsComposerEntryPointImplementation;
import com.facebook.messaging.composer.combinedexpression.plugins.buttons.entrypoint.ExpressionEditorActionEntryPoint;
import com.facebook.messaging.composer.writewithai.plugins.entrypoint.WriteWithAiEntryPoint;
import com.facebook.messaging.extensions.common.ExtensionIconModel;
import com.facebook.messaging.filesharing.plugins.entrypoint.FileShareComposerEntrypointImplementation;
import com.facebook.messaging.games.extension.discovery.GamesDiscoveryExtensionParams;
import com.facebook.messaging.games.plugins.composerentrypoint.discoverycomposerentrypoint.GamesDiscoveryComposerEntryPointImplementation;
import com.facebook.messaging.livelocation.params.LiveLocationParams;
import com.facebook.messaging.media.plugins.mediapicker.composerentrypoint.MediaPickerComposerEntryPointImplementation;
import com.facebook.messaging.media.resharehub.model.ReshareHubExtensionParams;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.plugins.montagecamera.composerentrypoint.MontageCameraComposerEntryPointImplementation;
import com.facebook.messaging.nativepagereply.plugins.businesstools.composerentrypoint.BusinessToolsComposerEntryPointImplementation;
import com.facebook.messaging.nativepagereply.plugins.savedreplies.composerentrypoint.BusinessInboxSavedRepliesComposerEntryPointImplementation;
import com.facebook.messaging.payments.plugins.core.composerentrypoint.P2pPaymentComposerEntryPointImplementation;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.plugins.core.composerentrypoint.PollingComposerEntryPointImplementation;
import com.facebook.messaging.publicchats.plugins.events.createeventcomposerentrypoint.PublicChatsCreateEventComposerEntryPointImplementation;
import com.facebook.messaging.publicchats.plugins.events.createeventcomposerentrypoint.params.PublicChatsEventExtensionParams;
import com.facebook.messaging.publicchats.plugins.prompts.composerentrypoint.CreatePromptComposerEntryPointImplementation;
import com.facebook.messaging.publicchats.prompts.composerextension.CreatePromptExtensionExtras;
import com.facebook.messaging.suggestedkeyboard.plugins.core.entrypoint.SuggestedEditorActionEntryPoint;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.stickers.model.Sticker;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8d5 */
/* loaded from: classes5.dex */
public final class C179948d5 {
    public final InterfaceC1518878t A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C179948d5(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C136746b2 c136746b2, C136756b3 c136756b3, EBB ebb, EnumC179928d3 enumC179928d3, ThreadKey threadKey, ThreadSummary threadSummary, MigColorScheme migColorScheme, InterfaceC165107nL interfaceC165107nL, Capabilities capabilities, String str) {
        InterfaceC1518878t aa9;
        switch (str.hashCode()) {
            case -2109576456:
                if (str.equals("TestMoreDrawer")) {
                    aa9 = new AAA(context, c0x0, fbUserSession, abstractC90674Kz, c136746b2, c136756b3, ebb, threadKey, threadSummary, migColorScheme, interfaceC165107nL, capabilities);
                    break;
                }
                throw C18P.A0h(str);
            case -2092731939:
                if (str.equals("ActionBar")) {
                    aa9 = new InterfaceC1518878t(context, c0x0, fbUserSession, abstractC90674Kz, c136746b2, c136756b3, ebb, enumC179928d3, threadKey, threadSummary, migColorScheme, interfaceC165107nL, capabilities) { // from class: X.8d7
                        public VoiceClipComposerEntryPointImplementation A01;
                        public MediaPickerComposerEntryPointImplementation A02;
                        public MontageCameraComposerEntryPointImplementation A03;
                        public BusinessToolsComposerEntryPointImplementation A04;
                        public BusinessInboxSavedRepliesComposerEntryPointImplementation A05;
                        public P2pPaymentComposerEntryPointImplementation A06;
                        public Object A07;
                        public Object A08;
                        public Object A09;
                        public Object A0A;
                        public Object A0B;
                        public Object A0C;
                        public Object A0D;
                        public String[] A0E;
                        public final Context A0F;
                        public final C0X0 A0G;
                        public final FbUserSession A0H;
                        public final AbstractC90674Kz A0J;
                        public final C136746b2 A0K;
                        public final C136756b3 A0L;
                        public final EBB A0M;
                        public final EnumC179928d3 A0N;
                        public final ThreadKey A0O;
                        public final ThreadSummary A0P;
                        public final MigColorScheme A0R;
                        public final InterfaceC165107nL A0S;
                        public final Capabilities A0T;
                        public final C4H2 A0I = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0Q = C1YE.A01;

                        public C179968d7(Context context2, C0X0 c0x02, FbUserSession fbUserSession2, AbstractC90674Kz abstractC90674Kz2, C136746b2 c136746b22, C136756b3 c136756b32, EBB ebb2, EnumC179928d3 enumC179928d32, ThreadKey threadKey2, ThreadSummary threadSummary2, MigColorScheme migColorScheme2, InterfaceC165107nL interfaceC165107nL2, Capabilities capabilities2) {
                            this.A0F = context2;
                            this.A0H = fbUserSession2;
                            this.A0J = abstractC90674Kz2;
                            this.A0M = ebb2;
                            this.A0N = enumC179928d32;
                            this.A0O = threadKey2;
                            this.A0P = threadSummary2;
                            this.A0T = capabilities2;
                            this.A0K = c136746b22;
                            this.A0G = c0x02;
                            this.A0L = c136756b32;
                            this.A0S = interfaceC165107nL2;
                            this.A0R = migColorScheme2;
                        }

                        private boolean A00() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A07 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0Q;
                                c1ye.A02("messaging.audio.voiceclip.composerentrypoint.VoiceClipComposerEntryPointImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0I.BZU("com.facebook.messaging.audio.plugins.voiceclip.VoiceClipComposerEntryPointCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC140806iJ.A00 != i || (bool = AbstractC140806iJ.A01) == null) ? AbstractC140806iJ.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A01 = new VoiceClipComposerEntryPointImplementation(this.A0F, this.A0H, this.A0L, this.A0M, this.A0N, this.A0O, this.A0P, this.A0T);
                                            this.A07 = C1Y5.A02;
                                        } else {
                                            this.A07 = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A07 = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A07 != C1Y5.A03;
                        }

                        private boolean A01() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A08 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0Q;
                                c1ye.A02("messaging.media.mediapicker.composerentrypoint.MediaPickerComposerEntryPointImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0I.BZU("com.facebook.messaging.media.plugins.mediapicker.MediaPickerKillSwitchKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC180088dO.A00 != i || (bool = AbstractC180088dO.A01) == null) ? AbstractC180088dO.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A02 = new MediaPickerComposerEntryPointImplementation(this.A0F, this.A0G, this.A0H, this.A0J, this.A0M, this.A0O, this.A0T);
                                            this.A08 = C1Y5.A02;
                                        } else {
                                            this.A08 = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A08 = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A08 != C1Y5.A03;
                        }

                        private boolean A02() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A09 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0Q;
                                c1ye.A02("messaging.montage.montagecamera.composerentrypoint.MontageCameraComposerEntryPointImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0I.BZU("com.facebook.messaging.montage.plugins.montagecamera.MontageCameraKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC180068dL.A00 != i || (bool = AbstractC180068dL.A01) == null) ? AbstractC180068dL.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A03 = new MontageCameraComposerEntryPointImplementation(this.A0F, this.A0H, this.A0M, this.A0P);
                                            this.A09 = C1Y5.A02;
                                        } else {
                                            this.A09 = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A09 = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A09 != C1Y5.A03;
                        }

                        private boolean A03() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A0A == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0Q;
                                c1ye.A02("messaging.nativepagereply.businesstools.composerentrypoint.BusinessToolsComposerEntryPointImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0I.BZU("com.facebook.messaging.nativepagereply.plugins.businesstools.BusinessToolsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC180118dV.A00 != i || (bool = AbstractC180118dV.A01) == null) ? AbstractC180118dV.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A04 = new BusinessToolsComposerEntryPointImplementation(this.A0H);
                                            this.A0A = C1Y5.A02;
                                        } else {
                                            this.A0A = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0A = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0A != C1Y5.A03;
                        }

                        private boolean A04() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A0B == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0Q;
                                c1ye.A02("messaging.nativepagereply.savedreplies.composerentrypoint.BusinessInboxSavedRepliesComposerEntryPointImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0I.BZU("com.facebook.messaging.nativepagereply.plugins.savedreplies.NativepagereplySavedrepliesKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC180108dR.A00 != i || (bool = AbstractC180108dR.A01) == null) ? AbstractC180108dR.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A05 = new BusinessInboxSavedRepliesComposerEntryPointImplementation(this.A0H);
                                            this.A0B = C1Y5.A02;
                                        } else {
                                            this.A0B = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0B = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0B != C1Y5.A03;
                        }

                        private boolean A05() {
                            boolean zBooleanValue;
                            if (this.A0C == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0Q;
                                c1ye.A02("messaging.payments.core.composerentrypoint.P2pPaymentComposerEntryPointImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0I.BZU("com.facebook.messaging.payments.plugins.core.PaymentsCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC182518iQ.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182518iQ.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            this.A06 = new P2pPaymentComposerEntryPointImplementation(this.A0F);
                                            this.A0C = C1Y5.A02;
                                        } else {
                                            this.A0C = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0C = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0C != C1Y5.A03;
                        }

                        private boolean A06() {
                            boolean zBooleanValue;
                            if (this.A0D == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0Q;
                                c1ye.A02("messaging.polling.core.composerentrypoint.PollingComposerEntryPointImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0I.BZU("com.facebook.messaging.polling.plugins.core.PollingCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC136356aK.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC136356aK.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            this.A0D = C1Y5.A02;
                                        } else {
                                            this.A0D = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0D = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0D != C1Y5.A03;
                        }

                        @Override // p000X.InterfaceC1518878t
                        public C180058dK AfS(String str2) {
                            long j;
                            String string;
                            String str3;
                            C180058dK c180058dK;
                            long j2;
                            boolean zA0F;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0Q;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "getComposerButton");
                            try {
                                try {
                                    try {
                                        if (str2.equals("polling") && A06()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.polling.core.composerentrypoint.PollingComposerEntryPointImplementation", "getComposerButton");
                                            c180058dK = PollingComposerEntryPointImplementation.A00(this.A0F);
                                            if (zA0F) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else if (str2.equals("camera") && A02()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.montage.montagecamera.composerentrypoint.MontageCameraComposerEntryPointImplementation", "getComposerButton");
                                            c180058dK = this.A03.A00();
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            if (str2.equals("gallery") && A01()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.media.mediapicker.composerentrypoint.MediaPickerComposerEntryPointImplementation", "getComposerButton");
                                                MediaPickerComposerEntryPointImplementation mediaPickerComposerEntryPointImplementation = this.A02;
                                                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A5e;
                                                string = mediaPickerComposerEntryPointImplementation.A00.getString(2132020551);
                                                str3 = "name";
                                                if (string != null) {
                                                    c180058dK = new C180058dK(null, enumC34131dQ, null, null, null, string, "gallery", false, false, false);
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                }
                                                C2N6.A07(string, str3);
                                                throw C0RU.createAndThrow();
                                            }
                                            if (str2.equals("saved_reply_v2") && A04()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.nativepagereply.savedreplies.composerentrypoint.BusinessInboxSavedRepliesComposerEntryPointImplementation", "getComposerButton");
                                                Context context2 = this.A0F;
                                                C24750yX.A0G(context2, 0);
                                                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A52;
                                                string = context2.getString(2132020558);
                                                str3 = "name";
                                                if (string != null) {
                                                    c180058dK = new C180058dK(null, enumC34131dQ2, null, null, null, string, "saved_reply_v2", false, false, false);
                                                    j2 = c1ye.A00;
                                                    if (Systrace.A0F(j2)) {
                                                        C0CT.A00(j2, 820237276);
                                                    }
                                                }
                                                C2N6.A07(string, str3);
                                                throw C0RU.createAndThrow();
                                            }
                                            if (str2.equals("payment") && A05()) {
                                                AbstractC165617oR.A1P(c1ye, "getComposerButton", atomicInteger);
                                                try {
                                                    try {
                                                        c180058dK = this.A06.A01(this.A0F, this.A0H, this.A0N, this.A0O, this.A0P);
                                                        C18P.A18(c1ye);
                                                    } catch (Exception e) {
                                                        throw e;
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    C0CT.A00(j, 820237276);
                                                    throw th;
                                                }
                                            } else {
                                                if (!str2.equals("voice_clip") || !A00()) {
                                                    if (!str2.equals("business_tools") || !A03()) {
                                                        return null;
                                                    }
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.nativepagereply.businesstools.composerentrypoint.BusinessToolsComposerEntryPointImplementation", "getComposerButton");
                                                    Context context3 = this.A0F;
                                                    C24750yX.A0G(context3, 0);
                                                    EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A1I;
                                                    string = context3.getString(2132020543);
                                                    str3 = "name";
                                                    if (string != null) {
                                                        c180058dK = new C180058dK(null, enumC34131dQ3, null, null, null, string, "business_tools", false, false, false);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    }
                                                    C2N6.A07(string, str3);
                                                    throw C0RU.createAndThrow();
                                                }
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.audio.voiceclip.composerentrypoint.VoiceClipComposerEntryPointImplementation", "getComposerButton");
                                                c180058dK = this.A01.A00();
                                                j2 = c1ye.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            }
                                        }
                                        return c180058dK;
                                    } finally {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                        }
                                        C0CT.A00(j, 820237276);
                                        throw th;
                                    }
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC1518878t
                        public String[] B1f() {
                            String[] strArr = this.A0E;
                            if (strArr != null) {
                                return strArr;
                            }
                            int i = this.A00;
                            if (i == -1) {
                                i = A06() ? 1 : 0;
                                if (A02()) {
                                    i++;
                                }
                                if (A01()) {
                                    i++;
                                }
                                if (A04()) {
                                    i++;
                                }
                                if (A05()) {
                                    i++;
                                }
                                if (A00()) {
                                    i++;
                                }
                                if (A03()) {
                                    i++;
                                }
                                this.A00 = i;
                            }
                            String[] strArr2 = new String[i];
                            int i2 = 0;
                            if (A06()) {
                                strArr2[0] = "polling";
                                i2 = 1;
                            }
                            if (A02()) {
                                strArr2[i2] = "camera";
                                i2++;
                            }
                            if (A01()) {
                                strArr2[i2] = "gallery";
                                i2++;
                            }
                            if (A04()) {
                                strArr2[i2] = "saved_reply_v2";
                                i2++;
                            }
                            if (A05()) {
                                strArr2[i2] = "payment";
                                i2++;
                            }
                            if (A00()) {
                                strArr2[i2] = "voice_clip";
                                i2++;
                            }
                            if (A03()) {
                                strArr2[i2] = "business_tools";
                            }
                            this.A0E = strArr2;
                            return strArr2;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:197:0x016d, code lost:
                        
                            if (com.facebook.systrace.Systrace.A0F(r1) != false) goto L198;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:151:0x00be  */
                        /* JADX WARN: Removed duplicated region for block: B:192:0x015d  */
                        @Override // p000X.InterfaceC1518878t
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public boolean BaS(String str2) {
                            long j;
                            boolean zA02;
                            long j2;
                            boolean zA0F;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0Q;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "isReallyNeeded");
                            try {
                                try {
                                    try {
                                        if (str2.equals("polling") && A06()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.polling.core.composerentrypoint.PollingComposerEntryPointImplementation", "isReallyNeeded");
                                            zA02 = PollingComposerEntryPointImplementation.A01(this.A0H, this.A0N, this.A0P, this.A0T);
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
                                            }
                                        } else {
                                            try {
                                                try {
                                                    if (str2.equals("camera") && A02()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.montage.montagecamera.composerentrypoint.MontageCameraComposerEntryPointImplementation", "isReallyNeeded");
                                                        zA02 = AbstractC180138dY.A00(this.A0H, this.A0N, this.A0T);
                                                        j2 = c1ye.A00;
                                                    } else {
                                                        try {
                                                            try {
                                                                if (str2.equals("gallery") && A01()) {
                                                                    atomicInteger.getAndIncrement();
                                                                    c1ye.A04("messaging.media.mediapicker.composerentrypoint.MediaPickerComposerEntryPointImplementation", "isReallyNeeded");
                                                                    zA02 = this.A02.A09.A00(2);
                                                                    if (zA0F) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                } else if (str2.equals("saved_reply_v2") && A04()) {
                                                                    atomicInteger.getAndIncrement();
                                                                    c1ye.A04("messaging.nativepagereply.savedreplies.composerentrypoint.BusinessInboxSavedRepliesComposerEntryPointImplementation", "isReallyNeeded");
                                                                    BusinessInboxSavedRepliesComposerEntryPointImplementation businessInboxSavedRepliesComposerEntryPointImplementation = this.A05;
                                                                    if (this.A0P != null) {
                                                                        C0M4 c0m4 = businessInboxSavedRepliesComposerEntryPointImplementation.A02.A00;
                                                                        if (((C2AO) c0m4.get()).A0C()) {
                                                                            zA02 = ((C2AO) c0m4.get()).A06() ? false : true;
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    if (str2.equals("payment") && A05()) {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A04("messaging.payments.core.composerentrypoint.P2pPaymentComposerEntryPointImplementation", "isReallyNeeded");
                                                                        zA02 = this.A06.A06(this.A0H, this.A0N, this.A0O, this.A0P, this.A0T);
                                                                        j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                        }
                                                                    } else if (str2.equals("voice_clip") && A00()) {
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A04("messaging.audio.voiceclip.composerentrypoint.VoiceClipComposerEntryPointImplementation", "isReallyNeeded");
                                                                        zA02 = this.A01.A02();
                                                                        j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                        }
                                                                    } else {
                                                                        if (!str2.equals("business_tools") || !A03()) {
                                                                            c1ye.A00();
                                                                            return false;
                                                                        }
                                                                        atomicInteger.getAndIncrement();
                                                                        c1ye.A04("messaging.nativepagereply.businesstools.composerentrypoint.BusinessToolsComposerEntryPointImplementation", "isReallyNeeded");
                                                                        BusinessToolsComposerEntryPointImplementation businessToolsComposerEntryPointImplementation = this.A04;
                                                                        if (!C2TH.A07(this.A0P)) {
                                                                            zA02 = ((C2AO) C273418w.A0D(businessToolsComposerEntryPointImplementation.A01)).A06();
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                            }
                                                                        }
                                                                    }
                                                                    C0CT.A00(j2, 820237276);
                                                                }
                                                            } finally {
                                                                th = th;
                                                                j = c1ye.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                }
                                                                C0CT.A00(j, 820237276);
                                                                throw th;
                                                            }
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                }
                                            } catch (Exception e2) {
                                                throw e2;
                                            }
                                        }
                                        return zA02;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                    }
                                } catch (Exception e3) {
                                    throw e3;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC1518878t
                        public boolean Bo4(Intent intent, String str2, int i, int i2) {
                            C18N.A19();
                            C1YE c1ye = this.A0Q;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onActivityResult");
                            c1ye.A00();
                            return false;
                        }

                        @Override // p000X.InterfaceC1518878t
                        public void Buo(String str2) {
                            long j;
                            long j2;
                            boolean zA0F;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0Q;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onClick");
                            try {
                                try {
                                    try {
                                        if (str2.equals("polling") && A06()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.polling.core.composerentrypoint.PollingComposerEntryPointImplementation", "onClick");
                                            ThreadKey threadKey2 = this.A0O;
                                            EBB ebb2 = this.A0M;
                                            C24750yX.A0I(threadKey2, ebb2);
                                            ebb2.D9l(GPQ.A01(threadKey2, new PollingInputParams(EnumC198449Za.POLL_COMPOSER_ENTRY_POINT, threadKey2, null, null, null, false)));
                                        } else if (str2.equals("camera") && A02()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.montage.montagecamera.composerentrypoint.MontageCameraComposerEntryPointImplementation", "onClick");
                                            this.A03.A01();
                                        } else if (str2.equals("gallery") && A01()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.media.mediapicker.composerentrypoint.MediaPickerComposerEntryPointImplementation", "onClick");
                                            MediaPickerComposerEntryPointImplementation mediaPickerComposerEntryPointImplementation = this.A02;
                                            C273418w.A0G(mediaPickerComposerEntryPointImplementation.A04);
                                            C205729pQ c205729pQ = (C205729pQ) AbstractC93744aC.A0e(mediaPickerComposerEntryPointImplementation.A03, 67993);
                                            if (!c205729pQ.A00) {
                                                C273418w.A0C(((C205739pR) C273418w.A0D(mediaPickerComposerEntryPointImplementation.A06)).A00).markerStart(5505171);
                                                c205729pQ.A00 = true;
                                            }
                                            ((C136726b0) mediaPickerComposerEntryPointImplementation.A07).A00.A0A.A08("gallery", C18M.A00(35));
                                            ((C114775aW) C273418w.A0D(mediaPickerComposerEntryPointImplementation.A05)).A0C("composer_tab_selected");
                                        } else {
                                            if (!str2.equals("saved_reply_v2") || !A04()) {
                                                if (str2.equals("payment") && A05()) {
                                                    AbstractC165617oR.A1P(c1ye, "onClick", atomicIntegerA15);
                                                    try {
                                                        try {
                                                            this.A06.A02(this.A0F, this.A0G, this.A0H, this.A0K, this.A0M, this.A0N, this.A0O, this.A0P);
                                                            if (zA0F) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        j = c1ye.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        C0CT.A00(j, 820237276);
                                                        throw th;
                                                    }
                                                } else if (str2.equals("voice_clip") && A00()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.audio.voiceclip.composerentrypoint.VoiceClipComposerEntryPointImplementation", "onClick");
                                                    this.A01.A01();
                                                } else if (str2.equals("business_tools") && A03()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.nativepagereply.businesstools.composerentrypoint.BusinessToolsComposerEntryPointImplementation", "onClick");
                                                    try {
                                                        try {
                                                            BusinessToolsComposerEntryPointImplementation businessToolsComposerEntryPointImplementation = this.A04;
                                                            EBB ebb3 = this.A0M;
                                                            ThreadKey threadKey3 = this.A0O;
                                                            C24750yX.A0I(ebb3, threadKey3);
                                                            C0M4 c0m4 = businessToolsComposerEntryPointImplementation.A01.A00;
                                                            ebb3.BjR(((C2AO) c0m4.get()).A0C() ? "saved_reply_v2" : "catalog");
                                                            C186888qm c186888qm = (C186888qm) C273418w.A0D(businessToolsComposerEntryPointImplementation.A02);
                                                            C186888qm.A00(c186888qm);
                                                            if (C2AO.A01()) {
                                                                ((C209569xr) C273418w.A0D(c186888qm.A01)).A00(C23A.A08);
                                                            }
                                                            if (C186888qm.A00(c186888qm).A05()) {
                                                                ((C209569xr) C273418w.A0D(c186888qm.A01)).A00(C23A.A01);
                                                            }
                                                            ((C209569xr) C273418w.A0D(c186888qm.A01)).A00(C23A.A07);
                                                            if (((C2AO) c0m4.get()).A05()) {
                                                                C205519oz c205519oz = (C205519oz) C273418w.A0D(businessToolsComposerEntryPointImplementation.A00);
                                                                String strValueOf = String.valueOf(threadKey3.A05);
                                                                String strA15 = AbstractC93734aB.A15(threadKey3);
                                                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205519oz.A00), "services_booking_mobile_client_event");
                                                                if (c62112rgA0A.isSampled()) {
                                                                    AbstractC165647oU.A11(c62112rgA0A, strValueOf, strA15);
                                                                    c62112rgA0A.A7f("event", "booking_admin_biim_appointment_tab_impression");
                                                                    c62112rgA0A.Beo();
                                                                }
                                                            }
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            j = c1ye.A00;
                                                            if (!Systrace.A0F(j)) {
                                                                throw th;
                                                            }
                                                            C0CT.A00(j, 820237276);
                                                            throw th;
                                                        }
                                                    } catch (Exception e2) {
                                                        throw e2;
                                                    }
                                                }
                                            }
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.nativepagereply.savedreplies.composerentrypoint.BusinessInboxSavedRepliesComposerEntryPointImplementation", "onClick");
                                            BusinessInboxSavedRepliesComposerEntryPointImplementation businessInboxSavedRepliesComposerEntryPointImplementation = this.A05;
                                            EBB ebb4 = this.A0M;
                                            C24750yX.A0G(ebb4, 0);
                                            ((C34419GQl) C273418w.A0D(businessInboxSavedRepliesComposerEntryPointImplementation.A01)).A06(businessInboxSavedRepliesComposerEntryPointImplementation.A00);
                                            ebb4.BjR("saved_reply_v2");
                                        }
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } finally {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                        }
                                        C0CT.A00(j, 820237276);
                                        throw th;
                                    }
                                } catch (Exception e3) {
                                    throw e3;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC1518878t
                        public void CFu(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0Q;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onMoreDrawerKeyboardOpened");
                            try {
                                if (str2.equals("payment") && A05()) {
                                    AbstractC165617oR.A1P(c1ye, "onMoreDrawerKeyboardOpened", atomicIntegerA15);
                                    try {
                                        try {
                                            this.A06.A04(this.A0H, this.A0N);
                                            C18P.A18(c1ye);
                                        } catch (Throwable th) {
                                            C18P.A18(c1ye);
                                            throw th;
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC1518878t
                        public void CFv(String str2) {
                            C18N.A19();
                            C1YE c1ye = this.A0Q;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onMoreDrawerKeyboardOpenedExposure");
                            c1ye.A00();
                        }

                        /* JADX WARN: Removed duplicated region for block: B:117:0x015c A[Catch: Exception -> 0x01c7, all -> 0x01c9, TryCatch #2 {Exception -> 0x01c7, blocks: (B:78:0x0023, B:84:0x004a, B:86:0x005d, B:88:0x008c, B:90:0x0092, B:92:0x0098, B:94:0x00ac, B:96:0x00bd, B:101:0x0111, B:102:0x0115, B:103:0x0116, B:105:0x011f, B:115:0x0154, B:112:0x013b, B:114:0x0144, B:117:0x015c, B:119:0x0165, B:121:0x0178, B:123:0x0181, B:125:0x01a5, B:126:0x01b2), top: B:139:0x0018, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:119:0x0165 A[Catch: Exception -> 0x01c7, all -> 0x01c9, TryCatch #2 {Exception -> 0x01c7, blocks: (B:78:0x0023, B:84:0x004a, B:86:0x005d, B:88:0x008c, B:90:0x0092, B:92:0x0098, B:94:0x00ac, B:96:0x00bd, B:101:0x0111, B:102:0x0115, B:103:0x0116, B:105:0x011f, B:115:0x0154, B:112:0x013b, B:114:0x0144, B:117:0x015c, B:119:0x0165, B:121:0x0178, B:123:0x0181, B:125:0x01a5, B:126:0x01b2), top: B:139:0x0018, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:121:0x0178 A[Catch: Exception -> 0x01c7, all -> 0x01c9, TryCatch #2 {Exception -> 0x01c7, blocks: (B:78:0x0023, B:84:0x004a, B:86:0x005d, B:88:0x008c, B:90:0x0092, B:92:0x0098, B:94:0x00ac, B:96:0x00bd, B:101:0x0111, B:102:0x0115, B:103:0x0116, B:105:0x011f, B:115:0x0154, B:112:0x013b, B:114:0x0144, B:117:0x015c, B:119:0x0165, B:121:0x0178, B:123:0x0181, B:125:0x01a5, B:126:0x01b2), top: B:139:0x0018, outer: #1 }] */
                        @Override // p000X.InterfaceC1518878t
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public void Ca0(String str2) {
                            C209569xr c209569xr;
                            C28051Cd c28051Cd;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0Q;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onThreadUpdated");
                            try {
                                try {
                                    try {
                                        if (!str2.equals("payment") || !A05()) {
                                            if (str2.equals("business_tools") && A03()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.nativepagereply.businesstools.composerentrypoint.BusinessToolsComposerEntryPointImplementation", "onThreadUpdated");
                                                BusinessToolsComposerEntryPointImplementation businessToolsComposerEntryPointImplementation = this.A04;
                                                EBB ebb2 = this.A0M;
                                                Context context2 = this.A0F;
                                                ThreadKey threadKey2 = this.A0O;
                                                ThreadSummary threadSummary2 = this.A0P;
                                                AbstractC93764aE.A13(ebb2, context2, threadKey2);
                                                if (!C2TH.A07(threadSummary2)) {
                                                    C0M4 c0m4 = businessToolsComposerEntryPointImplementation.A02.A00;
                                                    boolean zA03 = ((C186888qm) c0m4.get()).A03();
                                                    boolean zA04 = ((C186888qm) c0m4.get()).A04();
                                                    boolean zA02 = ((C186888qm) c0m4.get()).A02();
                                                    C186888qm c186888qm = (C186888qm) c0m4.get();
                                                    boolean zA022 = false;
                                                    if (!c186888qm.A03() && !c186888qm.A04() && !c186888qm.A02()) {
                                                        C2AO c2aoA00 = C186888qm.A00(c186888qm);
                                                        C1BN.A0G(AbstractC272018e.A05(65552));
                                                        if (c2aoA00.A05()) {
                                                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                                            C1DO c1do = C1DO.A07;
                                                            if (C18N.A1V(c1do, interfaceC90164IoA08, 2342159560451697885L)) {
                                                                C209569xr c209569xr2 = (C209569xr) C273418w.A0D(c186888qm.A01);
                                                                C0M4 c0m42 = c186888qm.A00.A00;
                                                                boolean zAc7 = C18N.A0R(c0m42).Ac7(C23A.A01, false);
                                                                zA022 = c209569xr2.A02(C18N.A0R(c0m42).Atr(C23A.A02, 0), C18O.A06(C273418w.A0B(c186888qm.A00), C23A.A06), C18N.A0A(c1do, C186888qm.A01(c186888qm), 36598026214773040L), C18N.A0A(c1do, C186888qm.A01(c186888qm), 36598026214838577L), zAc7);
                                                            }
                                                        }
                                                    }
                                                    if (zA03) {
                                                        if (zA04 && zA02 && zA022) {
                                                            throw AbstractC93744aC.A0V();
                                                        }
                                                        if (BusinessToolsComposerEntryPointImplementation.A00(context2, ebb2, 2132019586)) {
                                                            c209569xr = (C209569xr) C273418w.A0D(((C186888qm) c0m4.get()).A01);
                                                            c28051Cd = C23A.A03;
                                                            c209569xr.A01(c28051Cd, C23A.A06);
                                                        } else {
                                                            if (zA04) {
                                                            }
                                                            if (zA02) {
                                                                if (BusinessToolsComposerEntryPointImplementation.A00(context2, ebb2, 2132019587)) {
                                                                    c209569xr = (C209569xr) C273418w.A0D(((C186888qm) c0m4.get()).A01);
                                                                    c28051Cd = C23A.A04;
                                                                    c209569xr.A01(c28051Cd, C23A.A06);
                                                                }
                                                            }
                                                            if (zA022) {
                                                                if (BusinessToolsComposerEntryPointImplementation.A00(context2, ebb2, 2132019585)) {
                                                                    C205519oz c205519oz = (C205519oz) C273418w.A0D(businessToolsComposerEntryPointImplementation.A00);
                                                                    String strValueOf = String.valueOf(threadKey2.A05);
                                                                    String strA15 = AbstractC93734aB.A15(threadKey2);
                                                                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c205519oz.A00), "services_booking_mobile_client_event");
                                                                    if (c62112rgA0A.isSampled()) {
                                                                        AbstractC165647oU.A11(c62112rgA0A, strValueOf, strA15);
                                                                        c62112rgA0A.A7f("event", "booking_admin_biim_appointment_tab_tooltip_impression");
                                                                        c62112rgA0A.Beo();
                                                                    }
                                                                    c209569xr = (C209569xr) C273418w.A0D(((C186888qm) c0m4.get()).A01);
                                                                    c28051Cd = C23A.A02;
                                                                    c209569xr.A01(c28051Cd, C23A.A06);
                                                                }
                                                            }
                                                        }
                                                    } else if (!zA04) {
                                                        if (!zA02) {
                                                            if (!zA022) {
                                                            }
                                                        }
                                                        if (BusinessToolsComposerEntryPointImplementation.A00(context2, ebb2, 2132019587)) {
                                                        }
                                                        if (zA022) {
                                                        }
                                                    }
                                                    if (BusinessToolsComposerEntryPointImplementation.A00(context2, ebb2, 2132019588)) {
                                                        c209569xr = (C209569xr) C273418w.A0D(((C186888qm) c0m4.get()).A01);
                                                        c28051Cd = C23A.A05;
                                                        c209569xr.A01(c28051Cd, C23A.A06);
                                                    }
                                                    if (zA02) {
                                                    }
                                                    if (zA022) {
                                                    }
                                                }
                                            }
                                        }
                                        AbstractC165617oR.A1P(c1ye, "onThreadUpdated", atomicInteger);
                                        P2pPaymentComposerEntryPointImplementation p2pPaymentComposerEntryPointImplementation = this.A06;
                                        Context context3 = this.A0F;
                                        ThreadKey threadKey3 = this.A0O;
                                        p2pPaymentComposerEntryPointImplementation.A03(context3, this.A0H, this.A0M, this.A0N, threadKey3);
                                        C18P.A18(c1ye);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC1518878t
                        public void Cf5() {
                            C18N.A19();
                            C1YE c1ye = this.A0Q;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onZeroRatingDialogCancel");
                            c1ye.A00();
                        }

                        @Override // p000X.InterfaceC1518878t
                        public boolean Cf6(Integer num, Object obj, String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0Q;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onZeroRatingDialogConfirm");
                            try {
                                if (!str2.equals("payment") || !A05()) {
                                    c1ye.A00();
                                    return false;
                                }
                                AbstractC165617oR.A1P(c1ye, "onZeroRatingDialogConfirm", atomicIntegerA15);
                                try {
                                    try {
                                        P2pPaymentComposerEntryPointImplementation p2pPaymentComposerEntryPointImplementation = this.A06;
                                        Context context2 = this.A0F;
                                        FbUserSession fbUserSession2 = this.A0H;
                                        ThreadKey threadKey2 = this.A0O;
                                        return p2pPaymentComposerEntryPointImplementation.A05(context2, fbUserSession2, this.A0K, this.A0M, this.A0N, threadKey2, this.A0P, this.A0T, num, obj);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    C18P.A18(c1ye);
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case -1424598493:
                if (str.equals("EditorAction")) {
                    aa9 = new InterfaceC1518878t(context2, c0x02, fbUserSession2, abstractC90674Kz2, c136746b22, c136756b32, ebb2, threadKey2, threadSummary2, migColorScheme2, interfaceC165107nL2, capabilities2) { // from class: X.8d8
                        public ImagineComposerEntryPoint A01;
                        public StickerSuggestionsComposerEntryPointImplementation A02;
                        public ExpressionEditorActionEntryPoint A03;
                        public WriteWithAiEntryPoint A04;
                        public SuggestedEditorActionEntryPoint A05;
                        public Object A06;
                        public Object A07;
                        public Object A08;
                        public Object A09;
                        public Object A0A;
                        public String[] A0B;
                        public final Context A0C;
                        public final C0X0 A0D;
                        public final FbUserSession A0E;
                        public final AbstractC90674Kz A0G;
                        public final C136746b2 A0H;
                        public final C136756b3 A0I;
                        public final EBB A0J;
                        public final ThreadKey A0K;
                        public final ThreadSummary A0L;
                        public final MigColorScheme A0N;
                        public final InterfaceC165107nL A0O;
                        public final Capabilities A0P;
                        public final C4H2 A0F = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0M = C1YE.A01;

                        public C179978d8(Context context2, C0X0 c0x02, FbUserSession fbUserSession2, AbstractC90674Kz abstractC90674Kz2, C136746b2 c136746b22, C136756b3 c136756b32, EBB ebb2, ThreadKey threadKey2, ThreadSummary threadSummary2, MigColorScheme migColorScheme2, InterfaceC165107nL interfaceC165107nL2, Capabilities capabilities2) {
                            this.A0C = context2;
                            this.A0E = fbUserSession2;
                            this.A0G = abstractC90674Kz2;
                            this.A0J = ebb2;
                            this.A0K = threadKey2;
                            this.A0L = threadSummary2;
                            this.A0P = capabilities2;
                            this.A0H = c136746b22;
                            this.A0D = c0x02;
                            this.A0I = c136756b32;
                            this.A0O = interfaceC165107nL2;
                            this.A0N = migColorScheme2;
                        }

                        private boolean A00() {
                            boolean zBooleanValue;
                            if (this.A06 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0M;
                                c1ye.A02("messaging.aibot.core.imagine.composerentrypoint.button.ImagineComposerEntryPoint");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = C5TB.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5TB.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            Context context2 = this.A0C;
                                            EBB ebb2 = this.A0J;
                                            Capabilities capabilities2 = this.A0P;
                                            this.A01 = new ImagineComposerEntryPoint(context2, this.A0D, this.A0E, ebb2, this.A0K, capabilities2);
                                            this.A06 = C1Y5.A02;
                                        } else {
                                            this.A06 = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A06 = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A06 != C1Y5.A03;
                        }

                        private boolean A01() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A07 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0M;
                                c1ye.A02("messaging.composer.avatar.stickersuggestions.entrypoint.StickerSuggestionsComposerEntryPointImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.composer.avatar.plugins.stickersuggestions.StickerSuggestionsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC180028dF.A00 != i || (bool = AbstractC180028dF.A01) == null) ? AbstractC180028dF.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A02 = new StickerSuggestionsComposerEntryPointImplementation(this.A0C, this.A0E, this.A0K);
                                            this.A07 = C1Y5.A02;
                                        } else {
                                            this.A07 = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A07 = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A07 != C1Y5.A03;
                        }

                        private boolean A02() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A08 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0M;
                                c1ye.A02("messaging.composer.combinedexpression.buttons.entrypoint.ExpressionEditorActionEntryPoint");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.composer.combinedexpression.plugins.buttons.ComposerCombinedexpressionButtonsKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC865341a.A00 != i || (bool = AbstractC865341a.A01) == null) ? AbstractC865341a.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A03 = new ExpressionEditorActionEntryPoint(this.A0E, this.A0J, this.A0K);
                                            this.A08 = C1Y5.A02;
                                        } else {
                                            this.A08 = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A08 = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A08 != C1Y5.A03;
                        }

                        private boolean A03() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A09 == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0M;
                                c1ye.A02("messaging.composer.writewithai.entrypoint.WriteWithAiEntryPoint");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.composer.writewithai.plugins.ComposerWritewithaiKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC180048dI.A00 != i || (bool = AbstractC180048dI.A01) == null) ? AbstractC180048dI.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A04 = new WriteWithAiEntryPoint(this.A0C, this.A0D, this.A0E, this.A0J, this.A0K);
                                            this.A09 = C1Y5.A02;
                                        } else {
                                            this.A09 = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A09 = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A09 != C1Y5.A03;
                        }

                        private boolean A04() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A0A == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0M;
                                c1ye.A02("messaging.suggestedkeyboard.core.entrypoint.SuggestedEditorActionEntryPoint");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0F.BZU("com.facebook.messaging.suggestedkeyboard.plugins.core.SuggestedkeyboardCoreKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC180038dG.A00 != i || (bool = AbstractC180038dG.A01) == null) ? AbstractC180038dG.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            this.A05 = new SuggestedEditorActionEntryPoint(this.A0K);
                                            this.A0A = C1Y5.A02;
                                        } else {
                                            this.A0A = C1Y5.A03;
                                        }
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0A = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0A != C1Y5.A03;
                        }

                        @Override // p000X.InterfaceC1518878t
                        public C180058dK AfS(String str2) {
                            String string;
                            String str3;
                            C180058dK c180058dK;
                            long j;
                            String str4;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0M;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "getComposerButton");
                            try {
                                try {
                                    try {
                                        if (str2.equals("expression") && A02()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.composer.combinedexpression.buttons.entrypoint.ExpressionEditorActionEntryPoint", "getComposerButton");
                                            ExpressionEditorActionEntryPoint expressionEditorActionEntryPoint = this.A03;
                                            Context context2 = this.A0C;
                                            C24750yX.A0G(context2, 0);
                                            AbstractC29061Hl.A06(expressionEditorActionEntryPoint.A00, 68022);
                                            EnumC34131dQ enumC34131dQ = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163374889941L) ? EnumC34131dQ.A7E : EnumC34131dQ.A34;
                                            string = context2.getString(2132020548);
                                            str3 = "name";
                                            if (string != null) {
                                                c180058dK = new C180058dK(null, enumC34131dQ, null, null, null, string, "expression", false, false, false);
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            }
                                            C2N6.A07(string, str3);
                                            throw C0RU.createAndThrow();
                                        }
                                        if (str2.equals("imagine") && A00()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.imagine.composerentrypoint.button.ImagineComposerEntryPoint", "getComposerButton");
                                            ImagineComposerEntryPoint imagineComposerEntryPoint = this.A01;
                                            EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A70;
                                            string = imagineComposerEntryPoint.A01.getString(2132023733);
                                            str3 = "name";
                                            if (string != null) {
                                                c180058dK = new C180058dK(null, enumC34131dQ2, null, null, null, string, "imagine", false, false, false);
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            }
                                            C2N6.A07(string, str3);
                                            throw C0RU.createAndThrow();
                                        }
                                        if (!str2.equals("sticker_suggestions") || !A01()) {
                                            if (str2.equals("expression_search") && A04()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.suggestedkeyboard.core.entrypoint.SuggestedEditorActionEntryPoint", "getComposerButton");
                                                Context context3 = this.A0C;
                                                C24750yX.A0G(context3, 0);
                                                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A4s;
                                                string = context3.getString(2132020550);
                                                str3 = "name";
                                                if (string != null) {
                                                    c180058dK = new C180058dK(null, enumC34131dQ3, null, null, null, string, "expression_search", false, true, false);
                                                    j = c1ye.A00;
                                                    if (Systrace.A0F(j)) {
                                                        C0CT.A00(j, 820237276);
                                                    }
                                                }
                                                C2N6.A07(string, str3);
                                                throw C0RU.createAndThrow();
                                            }
                                            if (!str2.equals("write_with_ai") || !A03()) {
                                                return null;
                                            }
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.composer.writewithai.entrypoint.WriteWithAiEntryPoint", "getComposerButton");
                                            WriteWithAiEntryPoint writeWithAiEntryPoint = this.A04;
                                            EnumC34131dQ enumC34131dQ4 = EnumC34131dQ.A7w;
                                            string = writeWithAiEntryPoint.A00.getString(2132020562);
                                            str3 = "name";
                                            if (string != null) {
                                                c180058dK = new C180058dK(null, enumC34131dQ4, null, null, null, string, "write_with_ai", false, false, false);
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            }
                                            C2N6.A07(string, str3);
                                            throw C0RU.createAndThrow();
                                        }
                                        atomicInteger.getAndIncrement();
                                        c1ye.A04("messaging.composer.avatar.stickersuggestions.entrypoint.StickerSuggestionsComposerEntryPointImplementation", "getComposerButton");
                                        StickerSuggestionsComposerEntryPointImplementation stickerSuggestionsComposerEntryPointImplementation = this.A02;
                                        Sticker sticker = (Sticker) AbstractC12100Xa.A0a((List) ((StickerSuggestionsController) AbstractC29061Hl.A04(stickerSuggestionsComposerEntryPointImplementation.A00, stickerSuggestionsComposerEntryPointImplementation.A01, 66725)).A01.A01, 0);
                                        C03R c03rA00 = ((C168867uy) C273418w.A0D(stickerSuggestionsComposerEntryPointImplementation.A03)).A00(sticker);
                                        Uri uri = (Uri) c03rA00.first;
                                        boolean zA1U = AnonymousClass001.A1U(c03rA00.second);
                                        EnumC34131dQ enumC34131dQ5 = EnumC34131dQ.A0t;
                                        if (sticker == null || (str4 = sticker.A0D) == null) {
                                            str4 = "";
                                        }
                                        c180058dK = new C180058dK(uri, enumC34131dQ5, null, null, null, str4, "sticker_suggestions", zA1U, false, true);
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, 820237276);
                                        }
                                        return c180058dK;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC1518878t
                        public String[] B1f() {
                            String[] strArr = this.A0B;
                            if (strArr != null) {
                                return strArr;
                            }
                            int i = this.A00;
                            if (i == -1) {
                                i = A02() ? 1 : 0;
                                if (A00()) {
                                    i++;
                                }
                                if (A01()) {
                                    i++;
                                }
                                if (A04()) {
                                    i++;
                                }
                                if (A03()) {
                                    i++;
                                }
                                this.A00 = i;
                            }
                            String[] strArr2 = new String[i];
                            int i2 = 0;
                            if (A02()) {
                                strArr2[0] = "expression";
                                i2 = 1;
                            }
                            if (A00()) {
                                strArr2[i2] = "imagine";
                                i2++;
                            }
                            if (A01()) {
                                strArr2[i2] = "sticker_suggestions";
                                i2++;
                            }
                            if (A04()) {
                                strArr2[i2] = "expression_search";
                                i2++;
                            }
                            if (A03()) {
                                strArr2[i2] = "write_with_ai";
                            }
                            this.A0B = strArr2;
                            return strArr2;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:101:0x007e  */
                        /* JADX WARN: Removed duplicated region for block: B:111:0x00b3  */
                        /* JADX WARN: Removed duplicated region for block: B:135:0x011e A[Catch: all -> 0x0134, PHI: r1 r4
                          0x011e: PHI (r1v9 long) = (r1v3 long), (r1v4 long), (r1v6 long), (r1v8 long), (r1v10 long) binds: [B:132:0x0115, B:123:0x00e5, B:114:0x00bc, B:134:0x011c, B:86:0x0036] A[DONT_GENERATE, DONT_INLINE]
                          0x011e: PHI (r4v11 boolean) = (r4v1 boolean), (r4v2 boolean), (r4v4 boolean), (r4v7 boolean), (r4v12 boolean) binds: [B:132:0x0115, B:123:0x00e5, B:114:0x00bc, B:134:0x011c, B:86:0x0036] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0134, blocks: (B:78:0x000e, B:80:0x0016, B:82:0x001c, B:84:0x002e, B:135:0x011e, B:141:0x012b, B:142:0x012e, B:87:0x0038, B:89:0x0040, B:91:0x0046, B:133:0x0116, B:102:0x0081, B:104:0x0089, B:106:0x008f, B:112:0x00b4, B:115:0x00bd, B:117:0x00c5, B:119:0x00cb, B:121:0x00dd, B:124:0x00e6, B:126:0x00ee, B:128:0x00f4, B:130:0x010d, B:83:0x0024, B:139:0x0129, B:92:0x004e, B:94:0x005a, B:96:0x0060, B:98:0x0071, B:100:0x0076, B:107:0x0097, B:109:0x00a1, B:120:0x00d3, B:129:0x00fc), top: B:148:0x000e, inners: #2 }] */
                        @Override // p000X.InterfaceC1518878t
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public boolean BaS(String str2) {
                            boolean zA03;
                            long j;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0M;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "isReallyNeeded");
                            try {
                                try {
                                    try {
                                        if (str2.equals("expression") && A02()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.composer.combinedexpression.buttons.entrypoint.ExpressionEditorActionEntryPoint", "isReallyNeeded");
                                            zA03 = !this.A03.A02.A16();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else if (str2.equals("imagine") && A00()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.imagine.composerentrypoint.button.ImagineComposerEntryPoint", "isReallyNeeded");
                                            ImagineComposerEntryPoint imagineComposerEntryPoint = this.A01;
                                            Context context2 = imagineComposerEntryPoint.A01;
                                            Capabilities capabilities2 = imagineComposerEntryPoint.A06;
                                            if (AbstractC31971Xk.A00(context2) || !C8Uf.A00(capabilities2)) {
                                                zA03 = false;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            } else {
                                                if (C18N.A1V(C1DO.A0A, C1CO.A03(), 72341001749928225L)) {
                                                    zA03 = true;
                                                    if (imagineComposerEntryPoint.A00 == null) {
                                                        imagineComposerEntryPoint.A00 = C18O.A0e();
                                                    }
                                                }
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                }
                                            }
                                        } else if (str2.equals("sticker_suggestions") && A01()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.composer.avatar.stickersuggestions.entrypoint.StickerSuggestionsComposerEntryPointImplementation", "isReallyNeeded");
                                            StickerSuggestionsComposerEntryPointImplementation stickerSuggestionsComposerEntryPointImplementation = this.A02;
                                            if (!stickerSuggestionsComposerEntryPointImplementation.A04.A16()) {
                                                zA03 = C18N.A1X(AbstractC165617oR.A0Q(stickerSuggestionsComposerEntryPointImplementation.A02), 72343522895800317L);
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                            }
                                        } else if (str2.equals("expression_search") && A04()) {
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.suggestedkeyboard.core.entrypoint.SuggestedEditorActionEntryPoint", "isReallyNeeded");
                                            zA03 = !this.A05.A00.A16();
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        } else {
                                            if (!str2.equals("write_with_ai") || !A03()) {
                                                c1ye.A00();
                                                return false;
                                            }
                                            atomicInteger.getAndIncrement();
                                            c1ye.A04("messaging.composer.writewithai.entrypoint.WriteWithAiEntryPoint", "isReallyNeeded");
                                            WriteWithAiEntryPoint writeWithAiEntryPoint = this.A04;
                                            zA03 = ((C146706t0) C273418w.A0D(writeWithAiEntryPoint.A04)).A03(writeWithAiEntryPoint.A06, false);
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                        }
                                        return zA03;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } finally {
                                c1ye.A00();
                            }
                        }

                        @Override // p000X.InterfaceC1518878t
                        public boolean Bo4(Intent intent, String str2, int i, int i2) {
                            C18N.A19();
                            C1YE c1ye = this.A0M;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onActivityResult");
                            c1ye.A00();
                            return false;
                        }

                        @Override // p000X.InterfaceC1518878t
                        public void Buo(String str2) {
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = this.A0M;
                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onClick");
                            try {
                                try {
                                    try {
                                        if (str2.equals("expression") && A02()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.composer.combinedexpression.buttons.entrypoint.ExpressionEditorActionEntryPoint", "onClick");
                                            ExpressionEditorActionEntryPoint expressionEditorActionEntryPoint = this.A03;
                                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                            if (mobileConfigUnsafeContext.Ac4(36317483247678038L)) {
                                                C136646ar c136646ar = ((C136726b0) expressionEditorActionEntryPoint.A01).A00;
                                                ComposerKeyboardManager composerKeyboardManager = c136646ar.A0A;
                                                String str3 = c136646ar.A0Y;
                                                ComposerKeyboardManager.A02(composerKeyboardManager, null, str3 != null ? str3 : "suggested_expression", null);
                                            } else {
                                                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36317483247415893L);
                                                EBB ebb2 = expressionEditorActionEntryPoint.A01;
                                                if (zAc4) {
                                                    ebb2.BjR("suggested_expression");
                                                } else {
                                                    ((C136726b0) ebb2).A00.A0B.D9W();
                                                }
                                            }
                                        } else if (str2.equals("imagine") && A00()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.imagine.composerentrypoint.button.ImagineComposerEntryPoint", "onClick");
                                            ImagineComposerEntryPoint imagineComposerEntryPoint = this.A01;
                                            AbstractC202169iV.A00(imagineComposerEntryPoint.A01, imagineComposerEntryPoint.A02, imagineComposerEntryPoint.A04, imagineComposerEntryPoint.A05, imagineComposerEntryPoint.A00);
                                        } else if (str2.equals("sticker_suggestions") && A01()) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.composer.avatar.stickersuggestions.entrypoint.StickerSuggestionsComposerEntryPointImplementation", "onClick");
                                            StickerSuggestionsComposerEntryPointImplementation stickerSuggestionsComposerEntryPointImplementation = this.A02;
                                            EBB ebb3 = this.A0J;
                                            C24750yX.A0G(ebb3, 0);
                                            StickerSuggestionsController stickerSuggestionsController = (StickerSuggestionsController) AbstractC29061Hl.A04(stickerSuggestionsComposerEntryPointImplementation.A00, stickerSuggestionsComposerEntryPointImplementation.A01, 66725);
                                            List list = (List) stickerSuggestionsController.A01.A01;
                                            List list2 = stickerSuggestionsController.A08;
                                            ThreadKey threadKey2 = stickerSuggestionsController.A04;
                                            if (threadKey2 != null) {
                                                if (list.size() > 0) {
                                                    C207319sg c207319sg = (C207319sg) C273418w.A0D(stickerSuggestionsController.A0G);
                                                    String str4 = stickerSuggestionsController.A05;
                                                    String str5 = ((Sticker) list.get(0)).A0D;
                                                    C18P.A1I(str4, str5);
                                                    C40595JKl c40595JKl = (C40595JKl) C273418w.A0D(c207319sg.A02);
                                                    String str6 = ((C209329xN) C273418w.A0D(c207319sg.A00)).A02;
                                                    String strA00 = ((C1719780x) C273418w.A0D(c207319sg.A01)).A00();
                                                    long j = Long.parseLong(str5);
                                                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40595JKl.A00), C18M.A00(1015));
                                                    if (c62112rgA0A.isSampled()) {
                                                        C193339Ak c193339Ak = new C193339Ak();
                                                        c193339Ak.A06("non_avatar_sticker_id", Long.valueOf(j));
                                                        c193339Ak.A07("referrer_surface", "message_thread");
                                                        c193339Ak.A07(AbstractC36434HSp.A00(3), strA00);
                                                        c193339Ak.A07(AbstractC93724aA.A00(7), str6);
                                                        c62112rgA0A.A7h(c193339Ak, "event_data");
                                                        c62112rgA0A.A7f(AbstractC36434HSp.A00(5), str4);
                                                        c62112rgA0A.A7f("product", AbstractC93724aA.A00(210));
                                                        c62112rgA0A.Beo();
                                                    }
                                                }
                                                ThreadKey threadKey3 = stickerSuggestionsController.A04;
                                                if (threadKey3 == null || !threadKey3.A15()) {
                                                    AbstractC42681u7.A02(null, null, new C22938AuA(stickerSuggestionsController, list2, threadKey2, (InterfaceC09350Kg) null, 35), stickerSuggestionsController.A09, 3);
                                                }
                                            }
                                            ebb3.BjR("suggested_expression");
                                            ebb3.D9Y("expression_search");
                                        } else {
                                            if (!str2.equals("expression_search") || !A04()) {
                                                if (str2.equals("write_with_ai") && A03()) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A04("messaging.composer.writewithai.entrypoint.WriteWithAiEntryPoint", "onClick");
                                                    WriteWithAiEntryPoint writeWithAiEntryPoint = this.A04;
                                                    String str7 = ((OneLineComposerView) ((C136726b0) writeWithAiEntryPoint.A05).A00.A0B).A0Z.A0P.A01().A00;
                                                    if (str7 != null) {
                                                        C6SQ c6sq = (C6SQ) C272118f.A01(68533);
                                                        AnonymousClass804 anonymousClass804 = (AnonymousClass804) C273418w.A0D(writeWithAiEntryPoint.A03);
                                                        C70z c70z = C70z.A02;
                                                        ThreadKey threadKey4 = writeWithAiEntryPoint.A06;
                                                        String string = c6sq.A00.toString();
                                                        FbUserSession fbUserSession2 = writeWithAiEntryPoint.A02;
                                                        Context context2 = writeWithAiEntryPoint.A00;
                                                        anonymousClass804.A06(context2, fbUserSession2, threadKey4, c70z, string, true);
                                                        C273418w.A0G(writeWithAiEntryPoint.A04);
                                                        if (C18N.A1X(C1CO.A08(), 36322976510791254L)) {
                                                            String strA0i = C18P.A0i();
                                                            Integer num = C0RG.A0E;
                                                            C21484AOm c21484AOm = new C21484AOm();
                                                            c21484AOm.A00 = str7;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            C40946JZb c40946JZb = new C40946JZb(EnumC39756IuP.A03, c21484AOm, str7, null, null, "");
                                                            C41751Jmw c41751Jmw = new C41751Jmw(C0RG.A00, true, true);
                                                            boolean zA19 = threadKey4.A19();
                                                            String strA0e = C18O.A0e();
                                                            MetaAILoggingParams metaAILoggingParams = new MetaAILoggingParams(EnumC40066Izg.MISC, null, strA0e, strA0i, null, null, null, null, null, null, null);
                                                            C209539xm c209539xm = 
                                                            /*  JADX ERROR: Method code generation error
                                                                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0268: CONSTRUCTOR (r13v1 'c209539xm' X.9xm) =  A[Catch: Exception -> 0x029b, all -> 0x029d, DECLARE_VAR, MD:():void (c)] call: X.9xm.<init>():void type: CONSTRUCTOR in method: X.8d8.Buo(java.lang.String):void, file: classes5.dex
                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                                                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                                                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                                                                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                                                	at jadx.core.codegen.RegionGen.connectElseIf(RegionGen.java:157)
                                                                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:136)
                                                                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:317)
                                                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:317)
                                                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                                                	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:317)
                                                                	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                                                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                                                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:298)
                                                                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:277)
                                                                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:410)
                                                                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                                                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                                                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                                                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                                                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                                                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                                                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: X.9xm, state: NOT_LOADED
                                                                	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:306)
                                                                	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                                                	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                                                	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                                                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                                                	... 69 more
                                                                */
                                                            /*
                                                                Method dump skipped, instructions count: 683
                                                                To view this dump change 'Code comments level' option to 'DEBUG'
                                                            */
                                                            throw new UnsupportedOperationException("Method not decompiled: p000X.C179978d8.Buo(java.lang.String):void");
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public void CFu(String str2) {
                                                            C18N.A19();
                                                            C1YE c1ye = this.A0M;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onMoreDrawerKeyboardOpened");
                                                            c1ye.A00();
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public void CFv(String str2) {
                                                            C18N.A19();
                                                            C1YE c1ye = this.A0M;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onMoreDrawerKeyboardOpenedExposure");
                                                            c1ye.A00();
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public void Ca0(String str2) {
                                                            C18N.A19();
                                                            C1YE c1ye = this.A0M;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onThreadUpdated");
                                                            c1ye.A00();
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public void Cf5() {
                                                            C18N.A19();
                                                            C1YE c1ye = this.A0M;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onZeroRatingDialogCancel");
                                                            c1ye.A00();
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public boolean Cf6(Integer num, Object obj, String str2) {
                                                            C18N.A19();
                                                            C1YE c1ye = this.A0M;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onZeroRatingDialogConfirm");
                                                            c1ye.A00();
                                                            return false;
                                                        }
                                                    };
                                                    break;
                                                }
                                                throw C18P.A0h(str);
                                            case 1599891654:
                                                if (str.equals("MoreDrawer")) {
                                                    aa9 = new InterfaceC1518878t(context2, c0x02, fbUserSession2, abstractC90674Kz2, c136746b22, c136756b32, ebb2, enumC179928d32, threadKey2, threadSummary2, migColorScheme2, interfaceC165107nL2, capabilities2) { // from class: X.8d6
                                                        public ImagineComposerOverflowEntryPoint A01;
                                                        public MetaAIPromptSheetComposerEntryPointImpl A02;
                                                        public VoiceClipComposerEntryPointImplementation A03;
                                                        public MessengerCoreEventsCreationComposerEntryPointImpl A04;
                                                        public FileShareComposerEntrypointImplementation A05;
                                                        public GamesDiscoveryComposerEntryPointImplementation A06;
                                                        public MontageCameraComposerEntryPointImplementation A07;
                                                        public P2pPaymentComposerEntryPointImplementation A08;
                                                        public PublicChatsCreateEventComposerEntryPointImplementation A09;
                                                        public CreatePromptComposerEntryPointImplementation A0A;
                                                        public Object A0B;
                                                        public Object A0C;
                                                        public Object A0D;
                                                        public Object A0E;
                                                        public Object A0F;
                                                        public Object A0G;
                                                        public Object A0H;
                                                        public Object A0I;
                                                        public Object A0J;
                                                        public Object A0K;
                                                        public Object A0L;
                                                        public Object A0M;
                                                        public Object A0N;
                                                        public Object A0O;
                                                        public String[] A0P;
                                                        public final Context A0Q;
                                                        public final C0X0 A0R;
                                                        public final FbUserSession A0S;
                                                        public final AbstractC90674Kz A0U;
                                                        public final C136746b2 A0V;
                                                        public final C136756b3 A0W;
                                                        public final EBB A0X;
                                                        public final EnumC179928d3 A0Y;
                                                        public final ThreadKey A0Z;
                                                        public final ThreadSummary A0a;
                                                        public final MigColorScheme A0c;
                                                        public final InterfaceC165107nL A0d;
                                                        public final Capabilities A0e;
                                                        public final C4H2 A0T = C1Y9.A02;
                                                        public int A00 = -1;
                                                        public final C1YE A0b = C1YE.A01;

                                                        public C179958d6(Context context2, C0X0 c0x02, FbUserSession fbUserSession2, AbstractC90674Kz abstractC90674Kz2, C136746b2 c136746b22, C136756b3 c136756b32, EBB ebb2, EnumC179928d3 enumC179928d32, ThreadKey threadKey2, ThreadSummary threadSummary2, MigColorScheme migColorScheme2, InterfaceC165107nL interfaceC165107nL2, Capabilities capabilities2) {
                                                            this.A0Q = context2;
                                                            this.A0S = fbUserSession2;
                                                            this.A0U = abstractC90674Kz2;
                                                            this.A0X = ebb2;
                                                            this.A0Y = enumC179928d32;
                                                            this.A0Z = threadKey2;
                                                            this.A0a = threadSummary2;
                                                            this.A0e = capabilities2;
                                                            this.A0V = c136746b22;
                                                            this.A0R = c0x02;
                                                            this.A0W = c136756b32;
                                                            this.A0d = interfaceC165107nL2;
                                                            this.A0c = migColorScheme2;
                                                        }

                                                        public static final C180058dK A00(Context context2, String str2, boolean z) {
                                                            EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1T;
                                                            String string = context2.getString(z ? 2132021183 : 2132021182);
                                                            if (string != null) {
                                                                return new C180058dK(null, enumC34131dQ, C39L.A08, null, null, string, str2, false, false, false);
                                                            }
                                                            C2N6.A07(string, "name");
                                                            throw C0RU.createAndThrow();
                                                        }

                                                        private boolean A01() {
                                                            boolean zBooleanValue;
                                                            if (this.A0B == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.aibot.core.imagine.composerentrypoint.overflow.ImagineComposerOverflowEntryPoint");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zBooleanValue = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            Boolean boolA00 = C5TB.A00(i);
                                                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5TB.A01(c1ye, atomicInteger, i);
                                                                        }
                                                                        if (zBooleanValue) {
                                                                            Context context2 = this.A0Q;
                                                                            EBB ebb2 = this.A0X;
                                                                            Capabilities capabilities2 = this.A0e;
                                                                            this.A01 = new ImagineComposerOverflowEntryPoint(context2, this.A0R, this.A0S, ebb2, this.A0Z, capabilities2);
                                                                            this.A0B = C1Y5.A02;
                                                                        } else {
                                                                            this.A0B = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e) {
                                                                        this.A0B = C1Y5.A03;
                                                                        throw e;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0B != C1Y5.A03;
                                                        }

                                                        private boolean A02() {
                                                            boolean zBooleanValue;
                                                            if (this.A0C == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.aibot.core.promptsheet.composerentrypoint.MetaAIPromptSheetComposerEntryPointImpl");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zBooleanValue = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            Boolean boolA00 = C5TB.A00(i);
                                                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5TB.A01(c1ye, atomicInteger, i);
                                                                        }
                                                                        if (zBooleanValue) {
                                                                            this.A02 = new MetaAIPromptSheetComposerEntryPointImpl(this.A0Q, this.A0R, this.A0S, this.A0X, this.A0Z, this.A0c);
                                                                            this.A0C = C1Y5.A02;
                                                                        } else {
                                                                            this.A0C = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e) {
                                                                        this.A0C = C1Y5.A03;
                                                                        throw e;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0C != C1Y5.A03;
                                                        }

                                                        private boolean A03() {
                                                            boolean zA00;
                                                            Boolean bool;
                                                            if (this.A0D == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.audio.voiceclip.composerentrypoint.VoiceClipComposerEntryPointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.audio.plugins.voiceclip.VoiceClipComposerEntryPointCoreKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zA00 = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            zA00 = (AbstractC140806iJ.A00 != i || (bool = AbstractC140806iJ.A01) == null) ? AbstractC140806iJ.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                                                        }
                                                                        if (zA00) {
                                                                            this.A03 = new VoiceClipComposerEntryPointImplementation(this.A0Q, this.A0S, this.A0W, this.A0X, this.A0Y, this.A0Z, this.A0a, this.A0e);
                                                                            this.A0D = C1Y5.A02;
                                                                        } else {
                                                                            this.A0D = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e) {
                                                                        this.A0D = C1Y5.A03;
                                                                        throw e;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0D != C1Y5.A03;
                                                        }

                                                        private boolean A04() {
                                                            boolean zA00;
                                                            Boolean bool;
                                                            if (this.A0E == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.communitymessaging.mccoreevents.composerentrypoint.MessengerCoreEventsCreationComposerEntryPointImpl");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.communitymessaging.mccoreevents.plugins.CommunitymessagingMccoreeventsKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zA00 = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            zA00 = (AbstractC141186j2.A00 != i || (bool = AbstractC141186j2.A01) == null) ? AbstractC141186j2.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                                                        }
                                                                        if (zA00) {
                                                                            this.A04 = new MessengerCoreEventsCreationComposerEntryPointImpl(this.A0Q, this.A0S, this.A0X, this.A0a);
                                                                            this.A0E = C1Y5.A02;
                                                                        } else {
                                                                            this.A0E = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e) {
                                                                        this.A0E = C1Y5.A03;
                                                                        throw e;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0E != C1Y5.A03;
                                                        }

                                                        private boolean A05() {
                                                            boolean zA00;
                                                            Boolean bool;
                                                            if (this.A0F == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.communitymessaging.events.composerentrypoint.LegacyCommunityEventCreationComposerEntryPointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.communitymessaging.plugins.events.CommunitymessagingEventsKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zA00 = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            zA00 = (C5TA.A00 != i || (bool = C5TA.A01) == null) ? C5TA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                                                        }
                                                                        if (zA00) {
                                                                            this.A0F = C1Y5.A02;
                                                                        } else {
                                                                            this.A0F = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e) {
                                                                        this.A0F = C1Y5.A03;
                                                                        throw e;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0F != C1Y5.A03;
                                                        }

                                                        private boolean A06() {
                                                            boolean zBooleanValue;
                                                            Boolean bool;
                                                            if (this.A0G == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.filesharing.entrypoint.FileShareComposerEntrypointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.filesharing.plugins.FilesharingKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zBooleanValue = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            int i2 = AbstractC180478eF.A00;
                                                                            if (i2 != i || (bool = AbstractC180478eF.A01) == null) {
                                                                                if (AbstractC180478eF.A01 == null || i2 != i) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A03("messaging.filesharing.FilesharingKillSwitch");
                                                                                    try {
                                                                                        try {
                                                                                            AbstractC180478eF.A01 = true;
                                                                                            AbstractC180478eF.A00 = i;
                                                                                        } catch (Exception e) {
                                                                                            throw e;
                                                                                        }
                                                                                    } finally {
                                                                                        c1ye.A01();
                                                                                    }
                                                                                }
                                                                                zBooleanValue = AbstractC180478eF.A01.booleanValue();
                                                                            } else {
                                                                                zBooleanValue = bool.booleanValue();
                                                                            }
                                                                        }
                                                                        if (zBooleanValue) {
                                                                            this.A05 = new FileShareComposerEntrypointImplementation(this.A0Q, this.A0S, this.A0c);
                                                                            this.A0G = C1Y5.A02;
                                                                        } else {
                                                                            this.A0G = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e2) {
                                                                        this.A0G = C1Y5.A03;
                                                                        throw e2;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0G != C1Y5.A03;
                                                        }

                                                        private boolean A07() {
                                                            boolean zA00;
                                                            Boolean bool;
                                                            if (this.A0H == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.games.composerentrypoint.discoverycomposerentrypoint.GamesDiscoveryComposerEntryPointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.games.plugins.composerentrypoint.GamesComposerentrypointKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zA00 = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            zA00 = (AbstractC180458eB.A00 != i || (bool = AbstractC180458eB.A01) == null) ? AbstractC180458eB.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                                                        }
                                                                        if (zA00) {
                                                                            this.A06 = new GamesDiscoveryComposerEntryPointImplementation(this.A0Q, this.A0S, this.A0X, this.A0a, this.A0c, this.A0e);
                                                                            this.A0H = C1Y5.A02;
                                                                        } else {
                                                                            this.A0H = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e) {
                                                                        this.A0H = C1Y5.A03;
                                                                        throw e;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0H != C1Y5.A03;
                                                        }

                                                        private boolean A08() {
                                                            boolean zBooleanValue;
                                                            Boolean bool;
                                                            if (this.A0I == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.livelocation.entrypoint.composerentrypoint.LiveLocationComposerEntryPointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.livelocation.plugins.entrypoint.LiveLocationKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zBooleanValue = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            int i2 = AbstractC180428e6.A00;
                                                                            if (i2 != i || (bool = AbstractC180428e6.A01) == null) {
                                                                                if (AbstractC180428e6.A01 == null || i2 != i) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A03("messaging.livelocation.entrypoint.LiveLocationKillSwitch");
                                                                                    try {
                                                                                        try {
                                                                                            AbstractC180428e6.A01 = Boolean.valueOf(((C180438e7) new C271918d(66090).get()).A00());
                                                                                            AbstractC180428e6.A00 = i;
                                                                                        } finally {
                                                                                            c1ye.A01();
                                                                                        }
                                                                                    } catch (Exception e) {
                                                                                        throw e;
                                                                                    }
                                                                                }
                                                                                zBooleanValue = AbstractC180428e6.A01.booleanValue();
                                                                            } else {
                                                                                zBooleanValue = bool.booleanValue();
                                                                            }
                                                                        }
                                                                        if (zBooleanValue) {
                                                                            this.A0I = C1Y5.A02;
                                                                        } else {
                                                                            this.A0I = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e2) {
                                                                        this.A0I = C1Y5.A03;
                                                                        throw e2;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0I != C1Y5.A03;
                                                        }

                                                        private boolean A09() {
                                                            boolean zBooleanValue;
                                                            Boolean bool;
                                                            if (this.A0J == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.media.resharehub.composerentrypoint.ReshareHubComposerEntryPointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.media.plugins.resharehub.ReshareHubKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zBooleanValue = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            int i2 = AbstractC180408e4.A00;
                                                                            if (i2 != i || (bool = AbstractC180408e4.A01) == null) {
                                                                                if (AbstractC180408e4.A01 == null || i2 != i) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A03("messaging.media.resharehub.ReshareHubKillSwitch");
                                                                                    try {
                                                                                        try {
                                                                                            C272118f.A01(67994);
                                                                                            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                                                                            C24750yX.A0C(contextA00);
                                                                                            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                                                                                            FbUserSession fbUserSession2 = C19p.A07;
                                                                                            C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
                                                                                            AbstractC180408e4.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318475383289746L));
                                                                                            AbstractC180408e4.A00 = i;
                                                                                        } catch (Exception e) {
                                                                                            throw e;
                                                                                        }
                                                                                    } finally {
                                                                                        c1ye.A01();
                                                                                    }
                                                                                }
                                                                                zBooleanValue = AbstractC180408e4.A01.booleanValue();
                                                                            } else {
                                                                                zBooleanValue = bool.booleanValue();
                                                                            }
                                                                        }
                                                                        if (zBooleanValue) {
                                                                            this.A0J = C1Y5.A02;
                                                                        } else {
                                                                            this.A0J = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e2) {
                                                                        this.A0J = C1Y5.A03;
                                                                        throw e2;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0J != C1Y5.A03;
                                                        }

                                                        private boolean A0A() {
                                                            boolean zA00;
                                                            Boolean bool;
                                                            if (this.A0K == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.montage.montagecamera.composerentrypoint.MontageCameraComposerEntryPointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.montage.plugins.montagecamera.MontageCameraKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zA00 = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            zA00 = (AbstractC180068dL.A00 != i || (bool = AbstractC180068dL.A01) == null) ? AbstractC180068dL.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                                                        }
                                                                        if (zA00) {
                                                                            this.A07 = new MontageCameraComposerEntryPointImplementation(this.A0Q, this.A0S, this.A0X, this.A0a);
                                                                            this.A0K = C1Y5.A02;
                                                                        } else {
                                                                            this.A0K = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e) {
                                                                        this.A0K = C1Y5.A03;
                                                                        throw e;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0K != C1Y5.A03;
                                                        }

                                                        private boolean A0B() {
                                                            boolean zBooleanValue;
                                                            if (this.A0L == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.payments.core.composerentrypoint.P2pPaymentComposerEntryPointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.payments.plugins.core.PaymentsCoreKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zBooleanValue = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            Boolean boolA00 = AbstractC182518iQ.A00(i);
                                                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC182518iQ.A01(c1ye, atomicInteger, i);
                                                                        }
                                                                        if (zBooleanValue) {
                                                                            this.A08 = new P2pPaymentComposerEntryPointImplementation(this.A0Q);
                                                                            this.A0L = C1Y5.A02;
                                                                        } else {
                                                                            this.A0L = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e) {
                                                                        this.A0L = C1Y5.A03;
                                                                        throw e;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0L != C1Y5.A03;
                                                        }

                                                        private boolean A0C() {
                                                            boolean zBooleanValue;
                                                            if (this.A0M == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.polling.core.composerentrypoint.PollingComposerEntryPointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.polling.plugins.core.PollingCoreKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zBooleanValue = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            Boolean boolA00 = AbstractC136356aK.A00(i);
                                                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC136356aK.A01(c1ye, atomicInteger, i);
                                                                        }
                                                                        if (zBooleanValue) {
                                                                            this.A0M = C1Y5.A02;
                                                                        } else {
                                                                            this.A0M = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e) {
                                                                        this.A0M = C1Y5.A03;
                                                                        throw e;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0M != C1Y5.A03;
                                                        }

                                                        private boolean A0D() {
                                                            boolean zA00;
                                                            Boolean bool;
                                                            if (this.A0N == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.publicchats.events.createeventcomposerentrypoint.PublicChatsCreateEventComposerEntryPointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.publicchats.plugins.events.PublicchatsEventsKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zA00 = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            zA00 = (AbstractC180448e8.A00 != i || (bool = AbstractC180448e8.A01) == null) ? AbstractC180448e8.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                                                        }
                                                                        if (zA00) {
                                                                            this.A09 = new PublicChatsCreateEventComposerEntryPointImplementation(this.A0Q, this.A0S, this.A0X, this.A0a, this.A0c);
                                                                            this.A0N = C1Y5.A02;
                                                                        } else {
                                                                            this.A0N = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e) {
                                                                        this.A0N = C1Y5.A03;
                                                                        throw e;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0N != C1Y5.A03;
                                                        }

                                                        private boolean A0E() {
                                                            boolean zBooleanValue;
                                                            Boolean bool;
                                                            if (this.A0O == null) {
                                                                AtomicInteger atomicInteger = C1Y5.A04;
                                                                atomicInteger.getAndIncrement();
                                                                C1YE c1ye = this.A0b;
                                                                c1ye.A02("messaging.publicchats.prompts.composerentrypoint.CreatePromptComposerEntryPointImplementation");
                                                                try {
                                                                    try {
                                                                        Boolean boolBZU = this.A0T.BZU("com.facebook.messaging.publicchats.plugins.prompts.PublicchatsPromptsKillSwitch");
                                                                        if (boolBZU != null) {
                                                                            zBooleanValue = boolBZU.booleanValue();
                                                                        } else {
                                                                            int i = C1Y5.A00;
                                                                            int i2 = AbstractC180468eD.A00;
                                                                            if (i2 != i || (bool = AbstractC180468eD.A01) == null) {
                                                                                if (AbstractC180468eD.A01 == null || i2 != i) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A03("messaging.publicchats.prompts.PublicchatsPromptsKillSwitch");
                                                                                    try {
                                                                                        try {
                                                                                            AbstractC180468eD.A01 = true;
                                                                                            AbstractC180468eD.A00 = i;
                                                                                        } catch (Exception e) {
                                                                                            throw e;
                                                                                        }
                                                                                    } finally {
                                                                                        c1ye.A01();
                                                                                    }
                                                                                }
                                                                                zBooleanValue = AbstractC180468eD.A01.booleanValue();
                                                                            } else {
                                                                                zBooleanValue = bool.booleanValue();
                                                                            }
                                                                        }
                                                                        if (zBooleanValue) {
                                                                            this.A0A = new CreatePromptComposerEntryPointImplementation(this.A0Q, this.A0S, this.A0X, this.A0a);
                                                                            this.A0O = C1Y5.A02;
                                                                        } else {
                                                                            this.A0O = C1Y5.A03;
                                                                        }
                                                                        long j = c1ye.A00;
                                                                        if (Systrace.A0F(j)) {
                                                                            C0CT.A00(j, -1763805368);
                                                                        }
                                                                    } catch (Exception e2) {
                                                                        this.A0O = C1Y5.A03;
                                                                        throw e2;
                                                                    }
                                                                } catch (Throwable th) {
                                                                    C18P.A17(c1ye);
                                                                    throw th;
                                                                }
                                                            }
                                                            return this.A0O != C1Y5.A03;
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public C180058dK AfS(String str2) {
                                                            long j;
                                                            String string;
                                                            String str3;
                                                            C180058dK c180058dK;
                                                            long j2;
                                                            String string2;
                                                            String str4;
                                                            boolean zA0F;
                                                            AtomicInteger atomicIntegerA15 = C18N.A15();
                                                            C1YE c1ye = this.A0b;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "getComposerButton");
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (str2.equals("camera") && A0A()) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A04("messaging.montage.montagecamera.composerentrypoint.MontageCameraComposerEntryPointImplementation", "getComposerButton");
                                                                            c180058dK = this.A07.A00();
                                                                            if (zA0F) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        } else {
                                                                            if (str2.equals("imagine") && A01()) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye.A04("messaging.aibot.core.imagine.composerentrypoint.overflow.ImagineComposerOverflowEntryPoint", "getComposerButton");
                                                                                ImagineComposerOverflowEntryPoint imagineComposerOverflowEntryPoint = this.A01;
                                                                                int i = C18N.A1X(C273418w.A09(imagineComposerOverflowEntryPoint.A04), 36321052385166542L) ? 2132023734 : 2132023733;
                                                                                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3y;
                                                                                string = imagineComposerOverflowEntryPoint.A01.getString(i);
                                                                                str3 = "name";
                                                                                if (string != null) {
                                                                                    c180058dK = new C180058dK(null, enumC34131dQ, EnumC84673wg.A07, null, null, string, "imagine", false, false, false);
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                }
                                                                                C2N6.A07(string, str3);
                                                                                throw C0RU.createAndThrow();
                                                                            }
                                                                            if (str2.equals("meta_ai_prompt_sheet") && A02()) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye.A04("messaging.aibot.core.promptsheet.composerentrypoint.MetaAIPromptSheetComposerEntryPointImpl", "getComposerButton");
                                                                                MetaAIPromptSheetComposerEntryPointImpl metaAIPromptSheetComposerEntryPointImpl = this.A02;
                                                                                EnumC34131dQ enumC34131dQ2 = EnumC34131dQ.A41;
                                                                                string2 = metaAIPromptSheetComposerEntryPointImpl.A00.getString(2132031135);
                                                                                str4 = "name";
                                                                                if (string2 != null) {
                                                                                    c180058dK = new C180058dK(null, enumC34131dQ2, null, null, null, string2, "meta_ai_prompt_sheet", false, false, false);
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                }
                                                                                C2N6.A07(string2, str4);
                                                                                throw C0RU.createAndThrow();
                                                                            }
                                                                            if (str2.equals("reshare_hub") && A09()) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye.A04("messaging.media.resharehub.composerentrypoint.ReshareHubComposerEntryPointImplementation", "getComposerButton");
                                                                                Context context2 = this.A0Q;
                                                                                C24750yX.A0G(context2, 0);
                                                                                EnumC34131dQ enumC34131dQ3 = EnumC34131dQ.A5h;
                                                                                string = context2.getString(2132031708);
                                                                                str3 = "name";
                                                                                if (string != null) {
                                                                                    c180058dK = new C180058dK(null, enumC34131dQ3, C39L.A08, null, null, string, "reshare_hub", false, false, false);
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                }
                                                                                C2N6.A07(string, str3);
                                                                                throw C0RU.createAndThrow();
                                                                            }
                                                                            if (str2.equals("legacy_community_event_creation") && A05()) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye.A04("messaging.communitymessaging.events.composerentrypoint.LegacyCommunityEventCreationComposerEntryPointImplementation", "getComposerButton");
                                                                                Context context3 = this.A0Q;
                                                                                C24750yX.A0G(context3, 0);
                                                                                c180058dK = A00(context3, "legacy_community_event_creation", false);
                                                                                j2 = c1ye.A00;
                                                                                if (Systrace.A0F(j2)) {
                                                                                    C0CT.A00(j2, 820237276);
                                                                                }
                                                                            } else if (str2.equals("voice_clip") && A03()) {
                                                                                atomicIntegerA15.getAndIncrement();
                                                                                c1ye.A04("messaging.audio.voiceclip.composerentrypoint.VoiceClipComposerEntryPointImplementation", "getComposerButton");
                                                                                c180058dK = this.A03.A00();
                                                                                j2 = c1ye.A00;
                                                                                if (Systrace.A0F(j2)) {
                                                                                    C0CT.A00(j2, 820237276);
                                                                                }
                                                                            } else {
                                                                                if (str2.equals("livelocation") && A08()) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye.A04("messaging.livelocation.entrypoint.composerentrypoint.LiveLocationComposerEntryPointImplementation", "getComposerButton");
                                                                                    Context context4 = this.A0Q;
                                                                                    C24750yX.A0G(context4, 0);
                                                                                    EnumC34131dQ enumC34131dQ4 = EnumC34131dQ.A4m;
                                                                                    string = context4.getString(2132024723);
                                                                                    str3 = "name";
                                                                                    if (string != null) {
                                                                                        c180058dK = new C180058dK(null, enumC34131dQ4, EnumC45781zm.A02, null, null, string, "livelocation", false, false, false);
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                    }
                                                                                    C2N6.A07(string, str3);
                                                                                    throw C0RU.createAndThrow();
                                                                                }
                                                                                if (str2.equals("payment") && A0B()) {
                                                                                    AbstractC165617oR.A1P(c1ye, "getComposerButton", atomicIntegerA15);
                                                                                    try {
                                                                                        try {
                                                                                            c180058dK = this.A08.A01(this.A0Q, this.A0S, this.A0Y, this.A0Z, this.A0a);
                                                                                            C18P.A18(c1ye);
                                                                                        } catch (Exception e) {
                                                                                            throw e;
                                                                                        }
                                                                                    } catch (Throwable th) {
                                                                                        th = th;
                                                                                        j = c1ye.A00;
                                                                                        if (!Systrace.A0F(j)) {
                                                                                            throw th;
                                                                                        }
                                                                                        C0CT.A00(j, 820237276);
                                                                                        throw th;
                                                                                    }
                                                                                } else if (str2.equals("polling") && A0C()) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye.A04("messaging.polling.core.composerentrypoint.PollingComposerEntryPointImplementation", "getComposerButton");
                                                                                    c180058dK = PollingComposerEntryPointImplementation.A00(this.A0Q);
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                } else if (str2.equals("public_chats_event_creation") && A0D()) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye.A04("messaging.publicchats.events.createeventcomposerentrypoint.PublicChatsCreateEventComposerEntryPointImplementation", "getComposerButton");
                                                                                    c180058dK = A00(this.A09.A00, "public_chats_event_creation", false);
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                } else {
                                                                                    if (!str2.equals("smc_core_event_creation") || !A04()) {
                                                                                        if (str2.equals("games_discovery") && A07()) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.games.composerentrypoint.discoverycomposerentrypoint.GamesDiscoveryComposerEntryPointImplementation", "getComposerButton");
                                                                                            Context context5 = this.A06.A00;
                                                                                            EnumC34131dQ enumC34131dQ5 = EnumC34131dQ.A3r;
                                                                                            string = context5.getString(2132021742);
                                                                                            str3 = "name";
                                                                                            if (string != null) {
                                                                                                c180058dK = new C180058dK(null, enumC34131dQ5, C39L.A07, null, null, string, "games_discovery", false, false, false);
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                    C0CT.A00(j2, 820237276);
                                                                                                }
                                                                                            }
                                                                                            C2N6.A07(string, str3);
                                                                                            throw C0RU.createAndThrow();
                                                                                        }
                                                                                        if (str2.equals("public_chats_create_prompt") && A0E()) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.publicchats.prompts.composerentrypoint.CreatePromptComposerEntryPointImplementation", "getComposerButton");
                                                                                            CreatePromptComposerEntryPointImplementation createPromptComposerEntryPointImplementation = this.A0A;
                                                                                            EnumC34131dQ enumC34131dQ6 = EnumC34131dQ.A6S;
                                                                                            string2 = createPromptComposerEntryPointImplementation.A00.getString(2132031139);
                                                                                            str4 = "name";
                                                                                            if (string2 != null) {
                                                                                                c180058dK = new C180058dK(null, enumC34131dQ6, null, null, null, string2, "public_chats_create_prompt", false, false, false);
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                    C0CT.A00(j2, 820237276);
                                                                                                }
                                                                                            }
                                                                                            C2N6.A07(string2, str4);
                                                                                            throw C0RU.createAndThrow();
                                                                                        }
                                                                                        if (!str2.equals("file_share") || !A06()) {
                                                                                            return null;
                                                                                        }
                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                        c1ye.A04("messaging.filesharing.entrypoint.FileShareComposerEntrypointImplementation", "getComposerButton");
                                                                                        FileShareComposerEntrypointImplementation fileShareComposerEntrypointImplementation = this.A05;
                                                                                        EnumC34131dQ enumC34131dQ7 = EnumC34131dQ.A5R;
                                                                                        string = fileShareComposerEntrypointImplementation.A00.getString(2132032983);
                                                                                        str3 = "name";
                                                                                        if (string != null) {
                                                                                            int iAp5 = fileShareComposerEntrypointImplementation.A02.Ap5();
                                                                                            c180058dK = new C180058dK(null, enumC34131dQ7, new C2O6(iAp5, iAp5), null, null, string, "file_share", false, false, false);
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                        }
                                                                                        C2N6.A07(string, str3);
                                                                                        throw C0RU.createAndThrow();
                                                                                    }
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye.A04("messaging.communitymessaging.mccoreevents.composerentrypoint.MessengerCoreEventsCreationComposerEntryPointImpl", "getComposerButton");
                                                                                    Context context6 = this.A0Q;
                                                                                    C24750yX.A0G(context6, 0);
                                                                                    c180058dK = A00(context6, "smc_core_event_creation", true);
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        return c180058dK;
                                                                    } finally {
                                                                        th = th;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                        }
                                                                        C0CT.A00(j, 820237276);
                                                                        throw th;
                                                                    }
                                                                } catch (Exception e2) {
                                                                    throw e2;
                                                                }
                                                            } finally {
                                                                c1ye.A00();
                                                            }
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public String[] B1f() {
                                                            String[] strArr = this.A0P;
                                                            if (strArr != null) {
                                                                return strArr;
                                                            }
                                                            int i = this.A00;
                                                            if (i == -1) {
                                                                i = A0A() ? 1 : 0;
                                                                if (A01()) {
                                                                    i++;
                                                                }
                                                                if (A02()) {
                                                                    i++;
                                                                }
                                                                if (A09()) {
                                                                    i++;
                                                                }
                                                                if (A05()) {
                                                                    i++;
                                                                }
                                                                if (A03()) {
                                                                    i++;
                                                                }
                                                                if (A08()) {
                                                                    i++;
                                                                }
                                                                if (A0B()) {
                                                                    i++;
                                                                }
                                                                if (A0C()) {
                                                                    i++;
                                                                }
                                                                if (A0D()) {
                                                                    i++;
                                                                }
                                                                if (A04()) {
                                                                    i++;
                                                                }
                                                                if (A07()) {
                                                                    i++;
                                                                }
                                                                if (A0E()) {
                                                                    i++;
                                                                }
                                                                if (A06()) {
                                                                    i++;
                                                                }
                                                                this.A00 = i;
                                                            }
                                                            String[] strArr2 = new String[i];
                                                            int i2 = 0;
                                                            if (A0A()) {
                                                                strArr2[0] = "camera";
                                                                i2 = 1;
                                                            }
                                                            if (A01()) {
                                                                strArr2[i2] = "imagine";
                                                                i2++;
                                                            }
                                                            if (A02()) {
                                                                strArr2[i2] = "meta_ai_prompt_sheet";
                                                                i2++;
                                                            }
                                                            if (A09()) {
                                                                strArr2[i2] = "reshare_hub";
                                                                i2++;
                                                            }
                                                            if (A05()) {
                                                                strArr2[i2] = "legacy_community_event_creation";
                                                                i2++;
                                                            }
                                                            if (A03()) {
                                                                strArr2[i2] = "voice_clip";
                                                                i2++;
                                                            }
                                                            if (A08()) {
                                                                strArr2[i2] = "livelocation";
                                                                i2++;
                                                            }
                                                            if (A0B()) {
                                                                strArr2[i2] = "payment";
                                                                i2++;
                                                            }
                                                            if (A0C()) {
                                                                strArr2[i2] = "polling";
                                                                i2++;
                                                            }
                                                            if (A0D()) {
                                                                strArr2[i2] = "public_chats_event_creation";
                                                                i2++;
                                                            }
                                                            if (A04()) {
                                                                strArr2[i2] = "smc_core_event_creation";
                                                                i2++;
                                                            }
                                                            if (A07()) {
                                                                strArr2[i2] = "games_discovery";
                                                                i2++;
                                                            }
                                                            if (A0E()) {
                                                                strArr2[i2] = "public_chats_create_prompt";
                                                                i2++;
                                                            }
                                                            if (A06()) {
                                                                strArr2[i2] = "file_share";
                                                            }
                                                            this.A0P = strArr2;
                                                            return strArr2;
                                                        }

                                                        /* JADX WARN: Code restructure failed: missing block: B:496:0x0436, code lost:
                                                        
                                                            if (com.facebook.systrace.Systrace.A0F(r1) != false) goto L497;
                                                         */
                                                        /* JADX WARN: Removed duplicated region for block: B:284:0x0062  */
                                                        /* JADX WARN: Removed duplicated region for block: B:356:0x01c8  */
                                                        /* JADX WARN: Removed duplicated region for block: B:396:0x0294  */
                                                        /* JADX WARN: Removed duplicated region for block: B:429:0x0332 A[Catch: Exception -> 0x03d4, all -> 0x03d6, TryCatch #5 {Exception -> 0x03d4, blocks: (B:280:0x004f, B:282:0x005b, B:287:0x0066, B:289:0x0075, B:291:0x007a, B:297:0x009c, B:306:0x00d0, B:332:0x014e, B:341:0x0174, B:343:0x0194, B:345:0x01a5, B:348:0x01b1, B:352:0x01be, B:386:0x0249, B:388:0x0265, B:390:0x0276, B:393:0x027d, B:414:0x02df, B:416:0x02eb, B:418:0x0303, B:420:0x0314, B:422:0x031f, B:424:0x0327, B:425:0x0329, B:429:0x0332, B:431:0x033e, B:433:0x034a, B:435:0x0352, B:436:0x0354, B:440:0x035d, B:442:0x0365, B:443:0x0367, B:454:0x0388, B:449:0x0378, B:451:0x037c, B:464:0x03b0, B:466:0x03c3), top: B:517:0x003f, outer: #2 }] */
                                                        /* JADX WARN: Removed duplicated region for block: B:440:0x035d A[Catch: Exception -> 0x03d4, all -> 0x03d6, TryCatch #5 {Exception -> 0x03d4, blocks: (B:280:0x004f, B:282:0x005b, B:287:0x0066, B:289:0x0075, B:291:0x007a, B:297:0x009c, B:306:0x00d0, B:332:0x014e, B:341:0x0174, B:343:0x0194, B:345:0x01a5, B:348:0x01b1, B:352:0x01be, B:386:0x0249, B:388:0x0265, B:390:0x0276, B:393:0x027d, B:414:0x02df, B:416:0x02eb, B:418:0x0303, B:420:0x0314, B:422:0x031f, B:424:0x0327, B:425:0x0329, B:429:0x0332, B:431:0x033e, B:433:0x034a, B:435:0x0352, B:436:0x0354, B:440:0x035d, B:442:0x0365, B:443:0x0367, B:454:0x0388, B:449:0x0378, B:451:0x037c, B:464:0x03b0, B:466:0x03c3), top: B:517:0x003f, outer: #2 }] */
                                                        /* JADX WARN: Removed duplicated region for block: B:455:0x038f  */
                                                        /* JADX WARN: Removed duplicated region for block: B:458:0x0398  */
                                                        /* JADX WARN: Removed duplicated region for block: B:468:0x03ca  */
                                                        @Override // p000X.InterfaceC1518878t
                                                        /*
                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                        */
                                                        public boolean BaS(String str2) {
                                                            long j;
                                                            boolean zA1V;
                                                            long j2;
                                                            ThreadKey threadKey2;
                                                            long j3;
                                                            boolean zA0F;
                                                            ThreadKey threadKey3;
                                                            AtomicInteger atomicInteger = C1Y5.A04;
                                                            atomicInteger.getAndIncrement();
                                                            C1YE c1ye = this.A0b;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "isReallyNeeded");
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (str2.equals("camera") && A0A()) {
                                                                            atomicInteger.getAndIncrement();
                                                                            c1ye.A04("messaging.montage.montagecamera.composerentrypoint.MontageCameraComposerEntryPointImplementation", "isReallyNeeded");
                                                                            zA1V = AbstractC180138dY.A00(this.A0S, this.A0Y, this.A0e);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                            return zA1V;
                                                                        }
                                                                        try {
                                                                            try {
                                                                                if (str2.equals("imagine") && A01()) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A04("messaging.aibot.core.imagine.composerentrypoint.overflow.ImagineComposerOverflowEntryPoint", "isReallyNeeded");
                                                                                    ImagineComposerOverflowEntryPoint imagineComposerOverflowEntryPoint = this.A01;
                                                                                    Context context2 = imagineComposerOverflowEntryPoint.A01;
                                                                                    Capabilities capabilities2 = imagineComposerOverflowEntryPoint.A08;
                                                                                    if (!AbstractC31971Xk.A00(context2)) {
                                                                                        boolean z = C8Uf.A00(capabilities2);
                                                                                        zA1V = false;
                                                                                        if (z) {
                                                                                            imagineComposerOverflowEntryPoint.A04.A00.get();
                                                                                            if (C34781ei.A0j(imagineComposerOverflowEntryPoint.A07, false)) {
                                                                                                zA1V = true;
                                                                                                if (imagineComposerOverflowEntryPoint.A00 == null) {
                                                                                                    imagineComposerOverflowEntryPoint.A00 = AbstractC066106z.A00().toString();
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        j2 = c1ye.A00;
                                                                                    }
                                                                                    return zA1V;
                                                                                }
                                                                                if (str2.equals("meta_ai_prompt_sheet") && A02()) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A04("messaging.aibot.core.promptsheet.composerentrypoint.MetaAIPromptSheetComposerEntryPointImpl", "isReallyNeeded");
                                                                                    MetaAIPromptSheetComposerEntryPointImpl metaAIPromptSheetComposerEntryPointImpl = this.A02;
                                                                                    zA1V = ((C34781ei) metaAIPromptSheetComposerEntryPointImpl.A03.A00.get()).A0z(metaAIPromptSheetComposerEntryPointImpl.A00, metaAIPromptSheetComposerEntryPointImpl.A09);
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                    return zA1V;
                                                                                }
                                                                                if (str2.equals("reshare_hub") && A09()) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A04("messaging.media.resharehub.composerentrypoint.ReshareHubComposerEntryPointImplementation", "isReallyNeeded");
                                                                                    Capabilities capabilities3 = this.A0e;
                                                                                    C24750yX.A0G(capabilities3, 0);
                                                                                    zA1V = capabilities3.A00(138);
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                    return zA1V;
                                                                                }
                                                                                if (str2.equals("legacy_community_event_creation") && A05()) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A04("messaging.communitymessaging.events.composerentrypoint.LegacyCommunityEventCreationComposerEntryPointImplementation", "isReallyNeeded");
                                                                                    FbUserSession fbUserSession2 = this.A0S;
                                                                                    ThreadSummary threadSummary2 = this.A0a;
                                                                                    C24750yX.A0G(fbUserSession2, 1);
                                                                                    C180498eI c180498eI = (C180498eI) C1C7.A02(null, fbUserSession2, 67826);
                                                                                    zA1V = false;
                                                                                    if (threadSummary2 != null && threadSummary2.A0i.A17() && threadSummary2.A1K.contains(EnumC22728AqY.A08) && (threadKey3 = threadSummary2.A0g) != null) {
                                                                                        zA1V = c180498eI.A00(threadKey3.A0w());
                                                                                    }
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                    return zA1V;
                                                                                }
                                                                                if (str2.equals("voice_clip") && A03()) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A04("messaging.audio.voiceclip.composerentrypoint.VoiceClipComposerEntryPointImplementation", "isReallyNeeded");
                                                                                    zA1V = this.A03.A02();
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                    return zA1V;
                                                                                }
                                                                                if (str2.equals("livelocation") && A08()) {
                                                                                    atomicInteger.getAndIncrement();
                                                                                    c1ye.A04("messaging.livelocation.entrypoint.composerentrypoint.LiveLocationComposerEntryPointImplementation", "isReallyNeeded");
                                                                                    Capabilities capabilities4 = this.A0e;
                                                                                    FbUserSession fbUserSession3 = this.A0S;
                                                                                    C24750yX.A0G(capabilities4, 0);
                                                                                    C24750yX.A0G(fbUserSession3, 1);
                                                                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323663703724588L) || ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326167669660640L) || !capabilities4.A00(31)) {
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                    } else {
                                                                                        zA1V = ((C34331dm) C272118f.A01(67365)).A03(fbUserSession3, 51);
                                                                                        j2 = c1ye.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                        }
                                                                                    }
                                                                                    return zA1V;
                                                                                }
                                                                                try {
                                                                                    try {
                                                                                        if (str2.equals("payment") && A0B()) {
                                                                                            atomicInteger.getAndIncrement();
                                                                                            c1ye.A04("messaging.payments.core.composerentrypoint.P2pPaymentComposerEntryPointImplementation", "isReallyNeeded");
                                                                                            zA1V = this.A08.A06(this.A0S, this.A0Y, this.A0Z, this.A0a, this.A0e);
                                                                                            if (zA0F) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                        } else {
                                                                                            if (str2.equals("polling") && A0C()) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A04("messaging.polling.core.composerentrypoint.PollingComposerEntryPointImplementation", "isReallyNeeded");
                                                                                                zA1V = PollingComposerEntryPointImplementation.A01(this.A0S, this.A0Y, this.A0a, this.A0e);
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                }
                                                                                            } else if (str2.equals("public_chats_event_creation") && A0D()) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A04("messaging.publicchats.events.createeventcomposerentrypoint.PublicChatsCreateEventComposerEntryPointImplementation", "isReallyNeeded");
                                                                                                PublicChatsCreateEventComposerEntryPointImplementation publicChatsCreateEventComposerEntryPointImplementation = this.A09;
                                                                                                if (((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) C272118f.A01(68618))).Ac4(36318990780021530L)) {
                                                                                                    C113355Tl c113355Tl = (C113355Tl) AbstractC272018e.A05(100163);
                                                                                                    ThreadSummary threadSummary3 = publicChatsCreateEventComposerEntryPointImplementation.A02;
                                                                                                    zA1V = (c113355Tl.A09(threadSummary3) && C2TH.A08(threadSummary3)) || C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990780414750L);
                                                                                                    j2 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                    }
                                                                                                }
                                                                                            } else if (str2.equals("smc_core_event_creation") && A04()) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A04("messaging.communitymessaging.mccoreevents.composerentrypoint.MessengerCoreEventsCreationComposerEntryPointImpl", "isReallyNeeded");
                                                                                                zA1V = this.A04.A00(this.A0a, this.A0e);
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                }
                                                                                            } else if (str2.equals("games_discovery") && A07()) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A04("messaging.games.composerentrypoint.discoverycomposerentrypoint.GamesDiscoveryComposerEntryPointImplementation", "isReallyNeeded");
                                                                                                GamesDiscoveryComposerEntryPointImplementation gamesDiscoveryComposerEntryPointImplementation = this.A06;
                                                                                                if (gamesDiscoveryComposerEntryPointImplementation.A06.A00(155)) {
                                                                                                    gamesDiscoveryComposerEntryPointImplementation.A02.A00.get();
                                                                                                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317474656039490L)) {
                                                                                                        zA1V = false;
                                                                                                        j2 = c1ye.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                        }
                                                                                                    } else if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544766397765L)) {
                                                                                                        C271918d c271918dA00 = C271918d.A00(66265);
                                                                                                        ThreadSummary threadSummary4 = gamesDiscoveryComposerEntryPointImplementation.A04;
                                                                                                        if (threadSummary4 != null) {
                                                                                                            User user = (User) c271918dA00.get();
                                                                                                            if (AbstractC125395vI.A04(threadSummary4, user != null ? user.A17 : null)) {
                                                                                                            }
                                                                                                            zA1V = false;
                                                                                                            j2 = c1ye.A00;
                                                                                                            if (Systrace.A0F(j2)) {
                                                                                                            }
                                                                                                        } else if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313544766397765L)) {
                                                                                                            C271918d c271918d = new C271918d(66265);
                                                                                                            ThreadSummary threadSummary5 = gamesDiscoveryComposerEntryPointImplementation.A04;
                                                                                                            if (threadSummary5 == null) {
                                                                                                                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                                                                                                                ThreadSummary threadSummary6 = gamesDiscoveryComposerEntryPointImplementation.A04;
                                                                                                                if (!ThreadKey.A0q(threadSummary6 != null ? threadSummary6.A0i : null)) {
                                                                                                                    j3 = (threadSummary6 == null || (threadKey2 = threadSummary6.A0i) == null || !threadKey2.A1L()) ? 36319892722695949L : 36319892722630412L;
                                                                                                                    zA1V = false;
                                                                                                                    j2 = c1ye.A00;
                                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                                    }
                                                                                                                }
                                                                                                                zA1V = C18N.A1V(C1DO.A0A, interfaceC90164IoA08, j3);
                                                                                                                j2 = c1ye.A00;
                                                                                                                if (Systrace.A0F(j2)) {
                                                                                                                }
                                                                                                            } else {
                                                                                                                User user2 = (User) c271918d.get();
                                                                                                                if (AbstractC125395vI.A03(threadSummary5, user2 != null ? user2.A17 : null)) {
                                                                                                                }
                                                                                                                zA1V = false;
                                                                                                                j2 = c1ye.A00;
                                                                                                                if (Systrace.A0F(j2)) {
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else if (str2.equals("public_chats_create_prompt") && A0E()) {
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A04("messaging.publicchats.prompts.composerentrypoint.CreatePromptComposerEntryPointImplementation", "isReallyNeeded");
                                                                                                CreatePromptComposerEntryPointImplementation createPromptComposerEntryPointImplementation = this.A0A;
                                                                                                C113355Tl c113355Tl2 = (C113355Tl) AbstractC272018e.A05(100163);
                                                                                                ThreadSummary threadSummary7 = createPromptComposerEntryPointImplementation.A03;
                                                                                                if (c113355Tl2.A0A(threadSummary7)) {
                                                                                                    zA1V = C2TH.A0B(threadSummary7);
                                                                                                    j2 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                if (!str2.equals("file_share") || !A06()) {
                                                                                                    c1ye.A00();
                                                                                                    return false;
                                                                                                }
                                                                                                atomicInteger.getAndIncrement();
                                                                                                c1ye.A04("messaging.filesharing.entrypoint.FileShareComposerEntrypointImplementation", "isReallyNeeded");
                                                                                                FileShareComposerEntrypointImplementation fileShareComposerEntrypointImplementation = this.A05;
                                                                                                Capabilities capabilities5 = this.A0e;
                                                                                                ThreadSummary threadSummary8 = this.A0a;
                                                                                                C24750yX.A0G(capabilities5, 0);
                                                                                                zA1V = false;
                                                                                                if (threadSummary8 != null) {
                                                                                                    ThreadKey threadKey4 = threadSummary8.A0i;
                                                                                                    C24750yX.A0C(threadKey4);
                                                                                                    if (!threadKey4.A1J() && !AbstractC31971Xk.A00(fileShareComposerEntrypointImplementation.A00) && ((C8Ul) fileShareComposerEntrypointImplementation.A01.A00.get()).A00(threadKey4, false) && capabilities5.A00(56)) {
                                                                                                        zA1V = true;
                                                                                                    }
                                                                                                }
                                                                                                j2 = c1ye.A00;
                                                                                                if (Systrace.A0F(j2)) {
                                                                                                }
                                                                                            }
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                        return zA1V;
                                                                                    } catch (Exception e) {
                                                                                        throw e;
                                                                                    }
                                                                                } catch (Throwable th) {
                                                                                    th = th;
                                                                                    j = c1ye.A00;
                                                                                    if (!Systrace.A0F(j)) {
                                                                                        throw th;
                                                                                    }
                                                                                    C0CT.A00(j, 820237276);
                                                                                    throw th;
                                                                                }
                                                                            } catch (Exception e2) {
                                                                                throw e2;
                                                                            }
                                                                        } finally {
                                                                            th = th;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                            }
                                                                            C0CT.A00(j, 820237276);
                                                                            throw th;
                                                                        }
                                                                        return zA1V;
                                                                    } catch (Exception e3) {
                                                                        throw e3;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j = c1ye.A00;
                                                                    if (!Systrace.A0F(j)) {
                                                                        throw th;
                                                                    }
                                                                }
                                                            } finally {
                                                                c1ye.A00();
                                                            }
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public boolean Bo4(Intent intent, String str2, int i, int i2) {
                                                            boolean z;
                                                            Uri data;
                                                            AtomicInteger atomicIntegerA15 = C18N.A15();
                                                            C1YE c1ye = this.A0b;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onActivityResult");
                                                            try {
                                                                if (!str2.equals("file_share") || !A06()) {
                                                                    c1ye.A00();
                                                                    return false;
                                                                }
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.filesharing.entrypoint.FileShareComposerEntrypointImplementation", "onActivityResult");
                                                                try {
                                                                    try {
                                                                        EBB ebb2 = this.A0X;
                                                                        FbUserSession fbUserSession2 = this.A0S;
                                                                        Context context2 = this.A0Q;
                                                                        C24750yX.A0G(ebb2, 3);
                                                                        C18P.A1K(fbUserSession2, context2);
                                                                        if (i == 1920394 && i2 == -1) {
                                                                            z = true;
                                                                            if (intent != null && (data = intent.getData()) != null) {
                                                                                C1E6.A0E(new C190818yd(1, context2, fbUserSession2, ebb2), ((AnonymousClass469) C273418w.A0D(AbstractC205109oC.A00)).submit(new CallableC44924LCr(2, context2, data, fbUserSession2, ebb2)), (ExecutorService) C273418w.A0D(AbstractC205109oC.A02));
                                                                            }
                                                                        } else {
                                                                            z = false;
                                                                        }
                                                                        return z;
                                                                    } finally {
                                                                        C18P.A18(c1ye);
                                                                    }
                                                                } catch (Exception e) {
                                                                    throw e;
                                                                }
                                                            } finally {
                                                                c1ye.A00();
                                                            }
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public void Buo(String str2) {
                                                            long j;
                                                            long j2;
                                                            ThreadKey threadKey2;
                                                            boolean zA01;
                                                            boolean zA03;
                                                            ThreadKey threadKey3;
                                                            ThreadKey threadKey4;
                                                            ThreadKey threadKey5;
                                                            String str3;
                                                            boolean zA0F;
                                                            ThreadKey threadKey6;
                                                            Activity activity;
                                                            Activity activity2;
                                                            AtomicInteger atomicIntegerA15 = C18N.A15();
                                                            C1YE c1ye = this.A0b;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onClick");
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (str2.equals("camera") && A0A()) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A04("messaging.montage.montagecamera.composerentrypoint.MontageCameraComposerEntryPointImplementation", "onClick");
                                                                            this.A07.A01();
                                                                        } else if (str2.equals("imagine") && A01()) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A04("messaging.aibot.core.imagine.composerentrypoint.overflow.ImagineComposerOverflowEntryPoint", "onClick");
                                                                            ImagineComposerOverflowEntryPoint imagineComposerOverflowEntryPoint = this.A01;
                                                                            C2J8 c2j8 = (C2J8) C273418w.A0D(imagineComposerOverflowEntryPoint.A05);
                                                                            ThreadKey threadKey7 = imagineComposerOverflowEntryPoint.A07;
                                                                            c2j8.A0r(threadKey7, imagineComposerOverflowEntryPoint.A00);
                                                                            AbstractC202169iV.A00(imagineComposerOverflowEntryPoint.A01, imagineComposerOverflowEntryPoint.A02, imagineComposerOverflowEntryPoint.A06, threadKey7, imagineComposerOverflowEntryPoint.A00);
                                                                        } else if (str2.equals("meta_ai_prompt_sheet") && A02()) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A04("messaging.aibot.core.promptsheet.composerentrypoint.MetaAIPromptSheetComposerEntryPointImpl", "onClick");
                                                                            MetaAIPromptSheetComposerEntryPointImpl metaAIPromptSheetComposerEntryPointImpl = this.A02;
                                                                            C0X0 c0x02 = metaAIPromptSheetComposerEntryPointImpl.A01;
                                                                            if (!c0x02.A0B && (((activity = c0x02.A05.A00) == null || !activity.isFinishing()) && ((activity2 = c0x02.A05.A00) == null || !activity2.isDestroyed()))) {
                                                                                C2J8 c2j82 = (C2J8) C273418w.A0D(metaAIPromptSheetComposerEntryPointImpl.A06);
                                                                                ThreadKey threadKey8 = metaAIPromptSheetComposerEntryPointImpl.A09;
                                                                                c2j82.A0n(threadKey8);
                                                                                C273418w.A0G(metaAIPromptSheetComposerEntryPointImpl.A05);
                                                                                C209739yU.A00(threadKey8, "tap_composer_overflow_meta_ai");
                                                                                if (C30426EMp.A00((C30425EMo) C1Y5.A00(C18M.A00(1169), AbstractC93724aA.A00(581), C18N.A1Z())) != null) {
                                                                                    Context context2 = metaAIPromptSheetComposerEntryPointImpl.A00;
                                                                                    String strA0t = C18N.A0t(context2, 2132025656);
                                                                                    ((C143036mS) C273418w.A0D(metaAIPromptSheetComposerEntryPointImpl.A04)).A0M(context2, c0x02, C2ON.A0K, threadKey8, new C22410AlA(strA0t, metaAIPromptSheetComposerEntryPointImpl, 6), new C22410AlA(strA0t, metaAIPromptSheetComposerEntryPointImpl, 7));
                                                                                }
                                                                            }
                                                                        } else {
                                                                            try {
                                                                                try {
                                                                                    if (!str2.equals("reshare_hub") || !A09()) {
                                                                                        if (str2.equals("legacy_community_event_creation") && A05()) {
                                                                                            try {
                                                                                                atomicIntegerA15.getAndIncrement();
                                                                                                c1ye.A04("messaging.communitymessaging.events.composerentrypoint.LegacyCommunityEventCreationComposerEntryPointImplementation", "onClick");
                                                                                                try {
                                                                                                    EBB ebb2 = this.A0X;
                                                                                                    MigColorScheme migColorScheme2 = this.A0c;
                                                                                                    ThreadSummary threadSummary2 = this.A0a;
                                                                                                    C24750yX.A0I(ebb2, migColorScheme2);
                                                                                                    threadKey5 = threadSummary2 != null ? threadSummary2.A0i : null;
                                                                                                    if (threadKey5 == null) {
                                                                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                                                                    }
                                                                                                    if (threadSummary2 != null && (threadKey6 = threadSummary2.A0g) != null) {
                                                                                                        long jA0w = threadKey6.A0w();
                                                                                                        if (Long.valueOf(jA0w) != null) {
                                                                                                            ebb2.D9l(AbstractC26319CbS.A00(Pi7.A02, threadKey5, migColorScheme2, jA0w));
                                                                                                            j2 = c1ye.A00;
                                                                                                            if (Systrace.A0F(j2)) {
                                                                                                                C0CT.A00(j2, 820237276);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                                                } catch (Exception e) {
                                                                                                    throw e;
                                                                                                }
                                                                                            } finally {
                                                                                                th = th;
                                                                                                j = c1ye.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                }
                                                                                                C0CT.A00(j, 820237276);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                        if (str2.equals("voice_clip") && A03()) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.audio.voiceclip.composerentrypoint.VoiceClipComposerEntryPointImplementation", "onClick");
                                                                                            this.A03.A01();
                                                                                        } else if (str2.equals("livelocation") && A08()) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.livelocation.entrypoint.composerentrypoint.LiveLocationComposerEntryPointImplementation", "onClick");
                                                                                            EBB ebb3 = this.A0X;
                                                                                            C24750yX.A0G(ebb3, 0);
                                                                                            ebb3.ADI(C0RG.A0C, "composer", C18M.A00(209));
                                                                                        } else if (str2.equals("payment") && A0B()) {
                                                                                            AbstractC165617oR.A1P(c1ye, "onClick", atomicIntegerA15);
                                                                                            try {
                                                                                                try {
                                                                                                    this.A08.A02(this.A0Q, this.A0R, this.A0S, this.A0V, this.A0X, this.A0Y, this.A0Z, this.A0a);
                                                                                                    if (zA0F) {
                                                                                                        C0CT.A00(j2, 820237276);
                                                                                                    }
                                                                                                } catch (Throwable th) {
                                                                                                    th = th;
                                                                                                    j = c1ye.A00;
                                                                                                    if (!Systrace.A0F(j)) {
                                                                                                        throw th;
                                                                                                    }
                                                                                                    C0CT.A00(j, 820237276);
                                                                                                    throw th;
                                                                                                }
                                                                                            } catch (Exception e2) {
                                                                                                throw e2;
                                                                                            }
                                                                                        } else if (str2.equals("polling") && A0C()) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.polling.core.composerentrypoint.PollingComposerEntryPointImplementation", "onClick");
                                                                                            ThreadKey threadKey9 = this.A0Z;
                                                                                            EBB ebb4 = this.A0X;
                                                                                            C24750yX.A0I(threadKey9, ebb4);
                                                                                            ebb4.D9l(GPQ.A01(threadKey9, new PollingInputParams(EnumC198449Za.POLL_COMPOSER_ENTRY_POINT, threadKey9, null, null, null, false)));
                                                                                        } else if (str2.equals("public_chats_event_creation") && A0D()) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.publicchats.events.createeventcomposerentrypoint.PublicChatsCreateEventComposerEntryPointImplementation", "onClick");
                                                                                            PublicChatsCreateEventComposerEntryPointImplementation publicChatsCreateEventComposerEntryPointImplementation = this.A09;
                                                                                            EBB ebb5 = publicChatsCreateEventComposerEntryPointImplementation.A01;
                                                                                            EnumC32538FOo enumC32538FOo = EnumC32538FOo.A0C;
                                                                                            ThreadSummary threadSummary3 = publicChatsCreateEventComposerEntryPointImplementation.A02;
                                                                                            threadKey5 = threadSummary3 != null ? threadSummary3.A0i : null;
                                                                                            if (threadKey5 == null) {
                                                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                                                            }
                                                                                            if (threadSummary3 == null || (str3 = threadSummary3.A1s) == null) {
                                                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                                                            }
                                                                                            PublicChatsEventExtensionParams publicChatsEventExtensionParams = new PublicChatsEventExtensionParams();
                                                                                            publicChatsEventExtensionParams.A00 = threadKey5;
                                                                                            publicChatsEventExtensionParams.A01 = str3;
                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                            ebb5.D9l(EDJ.A03(publicChatsEventExtensionParams, new ExtensionIconModel(EnumC34141dR.A0h, publicChatsCreateEventComposerEntryPointImplementation.A03.B1d()), enumC32538FOo, 2132031201));
                                                                                        } else if (str2.equals("smc_core_event_creation") && A04()) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.communitymessaging.mccoreevents.composerentrypoint.MessengerCoreEventsCreationComposerEntryPointImpl", "onClick");
                                                                                            Context context3 = this.A0Q;
                                                                                            ThreadSummary threadSummary4 = this.A0a;
                                                                                            MigColorScheme migColorScheme3 = this.A0c;
                                                                                            AbstractC93754aD.A1K(context3, migColorScheme3);
                                                                                            if (threadSummary4 != null && (threadKey3 = threadSummary4.A0i) != null) {
                                                                                                Long lA0j = null;
                                                                                                if (threadKey3.A06 == C2M9.A09 && (threadKey4 = threadSummary4.A0g) != null) {
                                                                                                    lA0j = AbstractC165617oR.A0j(threadKey4);
                                                                                                }
                                                                                                AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "thread_view", "tap_chat_event_creation_entry", null, null, null));
                                                                                                C21081A4q c21081A4q = (C21081A4q) C272118f.A01(67852);
                                                                                                if (lA0j != null) {
                                                                                                    C21081A4q.A01(context3, migColorScheme3, C0RG.A0j, lA0j.longValue(), threadKey3.A0w());
                                                                                                } else {
                                                                                                    c21081A4q.A02(context3, threadKey3, migColorScheme3, C0RG.A0j);
                                                                                                }
                                                                                            }
                                                                                        } else if (str2.equals("games_discovery") && A07()) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.games.composerentrypoint.discoverycomposerentrypoint.GamesDiscoveryComposerEntryPointImplementation", "onClick");
                                                                                            GamesDiscoveryComposerEntryPointImplementation gamesDiscoveryComposerEntryPointImplementation = this.A06;
                                                                                            ((C27776D3o) AbstractC272018e.A05(82857)).A01(gamesDiscoveryComposerEntryPointImplementation.A01, C0RG.A0N, C0RG.A00);
                                                                                            ThreadSummary threadSummary5 = gamesDiscoveryComposerEntryPointImplementation.A04;
                                                                                            ThreadKey threadKey10 = threadSummary5 != null ? threadSummary5.A0i : null;
                                                                                            if (C18N.A1X(C1CO.A08(), 36313544765742400L)) {
                                                                                                User user = (User) C271918d.A00(66265).get();
                                                                                                zA01 = AbstractC125395vI.A01(threadSummary5, user != null ? user.A17 : null);
                                                                                            } else {
                                                                                                zA01 = false;
                                                                                            }
                                                                                            User user2 = (User) C271918d.A00(66265).get();
                                                                                            boolean zA02 = AbstractC125395vI.A02(threadSummary5, user2 != null ? user2.A17 : null);
                                                                                            C271918d c271918dA00 = C271918d.A00(66265);
                                                                                            if (threadSummary5 != null) {
                                                                                                User user3 = (User) c271918dA00.get();
                                                                                                zA03 = AbstractC125395vI.A03(threadSummary5, user3 != null ? user3.A17 : null);
                                                                                            } else {
                                                                                                zA03 = false;
                                                                                            }
                                                                                            gamesDiscoveryComposerEntryPointImplementation.A03.D9l(EDJ.A01(new GamesDiscoveryExtensionParams(threadKey10, zA01, zA02, zA03), new ExtensionIconModel(EnumC34141dR.A1h, gamesDiscoveryComposerEntryPointImplementation.A05.Axd())));
                                                                                        } else if (str2.equals("public_chats_create_prompt") && A0E()) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.publicchats.prompts.composerentrypoint.CreatePromptComposerEntryPointImplementation", "onClick");
                                                                                            CreatePromptComposerEntryPointImplementation createPromptComposerEntryPointImplementation = this.A0A;
                                                                                            ThreadSummary threadSummary6 = createPromptComposerEntryPointImplementation.A03;
                                                                                            if (threadSummary6 != null && (threadKey2 = threadSummary6.A0i) != null) {
                                                                                                C272118f.A01(68126);
                                                                                                C22369AkV.A06(AbstractC165617oR.A0j(threadKey2), 302, 156, C22369AkV.A00());
                                                                                                createPromptComposerEntryPointImplementation.A02.D9l(EDJ.A00(new CreatePromptExtensionExtras(threadKey2)));
                                                                                            }
                                                                                        } else if (str2.equals("file_share") && A06()) {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye.A04("messaging.filesharing.entrypoint.FileShareComposerEntrypointImplementation", "onClick");
                                                                                            try {
                                                                                                try {
                                                                                                    this.A05.A01(this.A0Q, this.A0R, this.A0X, this.A0d);
                                                                                                    j2 = c1ye.A00;
                                                                                                    if (Systrace.A0F(j2)) {
                                                                                                        C0CT.A00(j2, 820237276);
                                                                                                    }
                                                                                                } catch (Exception e3) {
                                                                                                    throw e3;
                                                                                                }
                                                                                            } catch (Throwable th2) {
                                                                                                th = th2;
                                                                                                j = c1ye.A00;
                                                                                                if (!Systrace.A0F(j)) {
                                                                                                    throw th;
                                                                                                }
                                                                                                C0CT.A00(j, 820237276);
                                                                                                throw th;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye.A04("messaging.media.resharehub.composerentrypoint.ReshareHubComposerEntryPointImplementation", "onClick");
                                                                                    EBB ebb6 = this.A0X;
                                                                                    ThreadKey threadKey11 = this.A0Z;
                                                                                    Context context4 = this.A0Q;
                                                                                    FbUserSession fbUserSession2 = this.A0S;
                                                                                    C24750yX.A0G(ebb6, 0);
                                                                                    C18Q.A0W(threadKey11, context4, fbUserSession2);
                                                                                    C271918d c271918d = new C271918d(context4, 66203);
                                                                                    C27796D4r c27796D4r = (C27796D4r) AbstractC272018e.A05(82140);
                                                                                    String strA0i = C18P.A0i();
                                                                                    Integer num = C0RG.A00;
                                                                                    C2N6.A07(num, "entry");
                                                                                    ReshareHubExtensionParams reshareHubExtensionParams = new ReshareHubExtensionParams(threadKey11, num, strA0i);
                                                                                    MigColorScheme migColorScheme4 = (MigColorScheme) c271918d.get();
                                                                                    ReshareHubTabModel reshareHubTabModelA01 = c27796D4r.A01(context4, fbUserSession2, threadKey11, strA0i);
                                                                                    if (reshareHubTabModelA01 == null) {
                                                                                        throw AnonymousClass001.A0O();
                                                                                    }
                                                                                    ebb6.D9l(EDJ.A03(reshareHubExtensionParams, new ExtensionIconModel(EnumC34141dR.A2k, migColorScheme4.B1d()), EnumC32538FOo.A0O, reshareHubTabModelA01.A01));
                                                                                    j2 = c1ye.A00;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                        C0CT.A00(j2, 820237276);
                                                                                    }
                                                                                } catch (Exception e4) {
                                                                                    throw e4;
                                                                                }
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                j = c1ye.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        }
                                                                        j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Exception e5) {
                                                                    throw e5;
                                                                }
                                                            } finally {
                                                                c1ye.A00();
                                                            }
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public void CFu(String str2) {
                                                            long j;
                                                            long j2;
                                                            boolean zA0F;
                                                            AtomicInteger atomicIntegerA15 = C18N.A15();
                                                            C1YE c1ye = this.A0b;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onMoreDrawerKeyboardOpened");
                                                            try {
                                                                if (str2.equals("payment") && A0B()) {
                                                                    AbstractC165617oR.A1P(c1ye, "onMoreDrawerKeyboardOpened", atomicIntegerA15);
                                                                    try {
                                                                        try {
                                                                            this.A08.A04(this.A0S, this.A0Y);
                                                                            if (zA0F) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                                throw th;
                                                                            }
                                                                            C0CT.A00(j, 820237276);
                                                                            throw th;
                                                                        }
                                                                    } catch (Exception e) {
                                                                        throw e;
                                                                    }
                                                                } else if (str2.equals("games_discovery") && A07()) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.games.composerentrypoint.discoverycomposerentrypoint.GamesDiscoveryComposerEntryPointImplementation", "onMoreDrawerKeyboardOpened");
                                                                    try {
                                                                        try {
                                                                            GamesDiscoveryComposerEntryPointImplementation gamesDiscoveryComposerEntryPointImplementation = this.A06;
                                                                            EnumC179928d3 enumC179928d32 = this.A0Y;
                                                                            C24750yX.A0G(enumC179928d32, 0);
                                                                            if (enumC179928d32 == EnumC179928d3.A04) {
                                                                                ((C27776D3o) AbstractC272018e.A05(82857)).A01(gamesDiscoveryComposerEntryPointImplementation.A01, C0RG.A0N, C0RG.A01);
                                                                            }
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        } catch (Exception e2) {
                                                                            throw e2;
                                                                        }
                                                                    } finally {
                                                                        th = th;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                        }
                                                                        C0CT.A00(j, 820237276);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } finally {
                                                                c1ye.A00();
                                                            }
                                                        }

                                                        /* JADX WARN: Finally extract failed */
                                                        @Override // p000X.InterfaceC1518878t
                                                        public void CFv(String str2) {
                                                            long j;
                                                            long j2;
                                                            AtomicInteger atomicIntegerA15 = C18N.A15();
                                                            C1YE c1ye = this.A0b;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onMoreDrawerKeyboardOpenedExposure");
                                                            try {
                                                                try {
                                                                    try {
                                                                        if (str2.equals("imagine") && A01()) {
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A04("messaging.aibot.core.imagine.composerentrypoint.overflow.ImagineComposerOverflowEntryPoint", "onMoreDrawerKeyboardOpenedExposure");
                                                                            ImagineComposerOverflowEntryPoint imagineComposerOverflowEntryPoint = this.A01;
                                                                            if (C8Uf.A00(imagineComposerOverflowEntryPoint.A08)) {
                                                                                C273418w.A0G(imagineComposerOverflowEntryPoint.A04);
                                                                                ThreadKey threadKey2 = imagineComposerOverflowEntryPoint.A07;
                                                                                C34781ei.A0j(threadKey2, true);
                                                                                ((C2J8) C273418w.A0D(imagineComposerOverflowEntryPoint.A05)).A0s(threadKey2, imagineComposerOverflowEntryPoint.A00);
                                                                            }
                                                                        } else {
                                                                            if (!str2.equals("meta_ai_prompt_sheet") || !A02()) {
                                                                                if (str2.equals("smc_core_event_creation") && A04()) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye.A04("messaging.communitymessaging.mccoreevents.composerentrypoint.MessengerCoreEventsCreationComposerEntryPointImpl", "onMoreDrawerKeyboardOpenedExposure");
                                                                                    try {
                                                                                        try {
                                                                                            MessengerCoreEventsCreationComposerEntryPointImpl messengerCoreEventsCreationComposerEntryPointImpl = this.A04;
                                                                                            ThreadSummary threadSummary2 = this.A0a;
                                                                                            Capabilities capabilities2 = this.A0e;
                                                                                            C24750yX.A0G(capabilities2, 1);
                                                                                            if (messengerCoreEventsCreationComposerEntryPointImpl.A00(threadSummary2, capabilities2)) {
                                                                                                AbstractC165627oS.A0a().A02(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "thread_view", "chat_event_creation_entry_rendered", null, null, null));
                                                                                            }
                                                                                            j2 = c1ye.A00;
                                                                                            if (Systrace.A0F(j2)) {
                                                                                                C0CT.A00(j2, 820237276);
                                                                                            }
                                                                                        } catch (Exception e) {
                                                                                            throw e;
                                                                                        }
                                                                                    } catch (Throwable th) {
                                                                                        th = th;
                                                                                        j = c1ye.A00;
                                                                                        if (!Systrace.A0F(j)) {
                                                                                            throw th;
                                                                                        }
                                                                                        C0CT.A00(j, 820237276);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            }
                                                                            atomicIntegerA15.getAndIncrement();
                                                                            c1ye.A04("messaging.aibot.core.promptsheet.composerentrypoint.MetaAIPromptSheetComposerEntryPointImpl", "onMoreDrawerKeyboardOpenedExposure");
                                                                            MetaAIPromptSheetComposerEntryPointImpl metaAIPromptSheetComposerEntryPointImpl = this.A02;
                                                                            C34781ei c34781ei = (C34781ei) C273418w.A0D(metaAIPromptSheetComposerEntryPointImpl.A03);
                                                                            ThreadKey threadKey3 = metaAIPromptSheetComposerEntryPointImpl.A09;
                                                                            if (c34781ei.A0z(metaAIPromptSheetComposerEntryPointImpl.A00, threadKey3)) {
                                                                                ((C2J8) C273418w.A0D(metaAIPromptSheetComposerEntryPointImpl.A06)).A0o(threadKey3);
                                                                            }
                                                                        }
                                                                        j2 = c1ye.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Exception e2) {
                                                                    throw e2;
                                                                }
                                                            } finally {
                                                                c1ye.A00();
                                                            }
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public void Ca0(String str2) {
                                                            long j;
                                                            int i;
                                                            ThreadKey threadKey2;
                                                            boolean zA0F;
                                                            long j2;
                                                            AtomicInteger atomicInteger = C1Y5.A04;
                                                            atomicInteger.getAndIncrement();
                                                            C1YE c1ye = this.A0b;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onThreadUpdated");
                                                            try {
                                                                if (str2.equals("payment") && A0B()) {
                                                                    atomicInteger.getAndIncrement();
                                                                    c1ye.A04("messaging.payments.core.composerentrypoint.P2pPaymentComposerEntryPointImplementation", "onThreadUpdated");
                                                                    try {
                                                                        try {
                                                                            this.A08.A03(this.A0Q, this.A0S, this.A0X, this.A0Y, this.A0Z);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        } finally {
                                                                            th = th;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                            }
                                                                            C0CT.A00(j, 820237276);
                                                                            throw th;
                                                                        }
                                                                    } catch (Exception e) {
                                                                        throw e;
                                                                    }
                                                                } else {
                                                                    try {
                                                                        try {
                                                                            if (str2.equals("smc_core_event_creation") && A04()) {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A04("messaging.communitymessaging.mccoreevents.composerentrypoint.MessengerCoreEventsCreationComposerEntryPointImpl", "onThreadUpdated");
                                                                                MessengerCoreEventsCreationComposerEntryPointImpl messengerCoreEventsCreationComposerEntryPointImpl = this.A04;
                                                                                C199839cY c199839cY = (C199839cY) AbstractC29061Hl.A06(messengerCoreEventsCreationComposerEntryPointImpl.A01, 66905);
                                                                                if (!c199839cY.A01.getBoolean("is_tooltip_displayed", false)) {
                                                                                    EBB ebb2 = messengerCoreEventsCreationComposerEntryPointImpl.A02;
                                                                                    Integer num = C0RG.A1O;
                                                                                    C2N6.A07(num, "nuxType");
                                                                                    String string = messengerCoreEventsCreationComposerEntryPointImpl.A00.getString(2132025333);
                                                                                    C2N6.A07(string, "title");
                                                                                    Integer num2 = C0RG.A00;
                                                                                    C2N6.A07(num2, "tooltipStyle");
                                                                                    if (ebb2.Bje(new C92454Ub(null, num, num2, "more_drawer", string, -58))) {
                                                                                        AbstractC165627oS.A0a().A02(new CommunityMessagingLoggerModel(null, null, null, null, null, null, null, "thread_view", "mc_fb_event_composer_tooltip_rendered", null, null, null));
                                                                                        C06F c06fAQD = c199839cY.A01.AQD();
                                                                                        c06fAQD.A0C("is_tooltip_displayed", true);
                                                                                        c06fAQD.A0D();
                                                                                    }
                                                                                }
                                                                            } else if (str2.equals("public_chats_create_prompt") && A0E()) {
                                                                                atomicInteger.getAndIncrement();
                                                                                c1ye.A04("messaging.publicchats.prompts.composerentrypoint.CreatePromptComposerEntryPointImplementation", "onThreadUpdated");
                                                                                CreatePromptComposerEntryPointImplementation createPromptComposerEntryPointImplementation = this.A0A;
                                                                                FbUserSession fbUserSession2 = createPromptComposerEntryPointImplementation.A01;
                                                                                ThreadSummary threadSummary2 = createPromptComposerEntryPointImplementation.A03;
                                                                                if (C2TH.A0B(threadSummary2)) {
                                                                                    if (C18N.A1V(C1DO.A09, AbstractC165637oT.A0d(), 36318990788279134L) && ((i = ((C199919cl) AbstractC29061Hl.A06(fbUserSession2, 66906)).A01.getInt("thread_impression_count_for_tooltip", 0)) == 4 || i == 6)) {
                                                                                        EBB ebb3 = createPromptComposerEntryPointImplementation.A02;
                                                                                        Integer num3 = C0RG.A1O;
                                                                                        C2N6.A07(num3, "nuxType");
                                                                                        String string2 = createPromptComposerEntryPointImplementation.A00.getString(2132031148);
                                                                                        C2N6.A07(string2, "title");
                                                                                        Integer num4 = C0RG.A00;
                                                                                        C2N6.A07(num4, "tooltipStyle");
                                                                                        if (ebb3.Bje(new C92454Ub(null, num3, num4, "more_drawer", string2, -58))) {
                                                                                            C272118f.A01(68126);
                                                                                            C22369AkV.A03(CO7.A0Y, (threadSummary2 == null || (threadKey2 = threadSummary2.A0i) == null) ? null : AbstractC165617oR.A0j(threadKey2), 342, 2, 155, C22369AkV.A00());
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (zA0F) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        } catch (Exception e2) {
                                                                            throw e2;
                                                                        }
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        C0CT.A00(j, 820237276);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } finally {
                                                                c1ye.A00();
                                                            }
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public void Cf5() {
                                                            C18N.A19();
                                                            C1YE c1ye = this.A0b;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onZeroRatingDialogCancel");
                                                            c1ye.A00();
                                                        }

                                                        @Override // p000X.InterfaceC1518878t
                                                        public boolean Cf6(Integer num, Object obj, String str2) {
                                                            long j;
                                                            boolean zA05;
                                                            long j2;
                                                            String string;
                                                            boolean zA0F;
                                                            AtomicInteger atomicIntegerA15 = C18N.A15();
                                                            C1YE c1ye = this.A0b;
                                                            c1ye.A05("messaging.composer.entrypoint.ComposerEntryPointInterfaceSpec", "onZeroRatingDialogConfirm");
                                                            try {
                                                                if (str2.equals("livelocation") && A08()) {
                                                                    try {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye.A04("messaging.livelocation.entrypoint.composerentrypoint.LiveLocationComposerEntryPointImplementation", "onZeroRatingDialogConfirm");
                                                                        try {
                                                                            EBB ebb2 = this.A0X;
                                                                            ThreadKey threadKey2 = this.A0Z;
                                                                            C24750yX.A0I(ebb2, threadKey2);
                                                                            if (num != C0RG.A0C) {
                                                                                zA05 = false;
                                                                            } else {
                                                                                ((C41801sJ) ((AbstractC90794Lp) C272118f.A01(98397))).A0N(null, AbstractC93724aA.A00(1674), null);
                                                                                if (obj == null || (string = obj.toString()) == null) {
                                                                                    string = StrictModeDI.empty;
                                                                                }
                                                                                ebb2.D9l(AbstractC33136FkZ.A00(new LiveLocationParams(threadKey2, string)));
                                                                                zA05 = true;
                                                                            }
                                                                            if (zA0F) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        } catch (Exception e) {
                                                                            throw e;
                                                                        }
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                            throw th;
                                                                        }
                                                                        C0CT.A00(j, 820237276);
                                                                        throw th;
                                                                    }
                                                                } else {
                                                                    if (!str2.equals("payment") || !A0B()) {
                                                                        c1ye.A00();
                                                                        return false;
                                                                    }
                                                                    AbstractC165617oR.A1P(c1ye, "onZeroRatingDialogConfirm", atomicIntegerA15);
                                                                    try {
                                                                        try {
                                                                            zA05 = this.A08.A05(this.A0Q, this.A0S, this.A0V, this.A0X, this.A0Y, this.A0Z, this.A0a, this.A0e, num, obj);
                                                                            j2 = c1ye.A00;
                                                                            if (Systrace.A0F(j2)) {
                                                                                C0CT.A00(j2, 820237276);
                                                                            }
                                                                        } catch (Exception e2) {
                                                                            throw e2;
                                                                        }
                                                                    } finally {
                                                                        th = th;
                                                                        j = c1ye.A00;
                                                                        if (!Systrace.A0F(j)) {
                                                                        }
                                                                        C0CT.A00(j, 820237276);
                                                                        throw th;
                                                                    }
                                                                }
                                                                return zA05;
                                                            } finally {
                                                                c1ye.A00();
                                                            }
                                                        }
                                                    };
                                                    break;
                                                }
                                                throw C18P.A0h(str);
                                            case 1666933099:
                                                if (str.equals("TestActionBar")) {
                                                    aa9 = new AA9(context2, c0x02, fbUserSession2, abstractC90674Kz2, c136746b22, c136756b32, ebb2, threadKey2, threadSummary2, migColorScheme2, interfaceC165107nL2, capabilities2);
                                                    break;
                                                }
                                                throw C18P.A0h(str);
                                            default:
                                                throw C18P.A0h(str);
                                        }
                                        this.A00 = aa9;
                                    }
                                }
