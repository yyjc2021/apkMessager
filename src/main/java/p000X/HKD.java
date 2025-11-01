package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.facebook.android.maps.StaticMapView$StaticMapOptions;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.Address;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.maps.FbStaticMapView;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.SentShareAttachment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.msys.mci.LoggingOption;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.sdk.mca.MailboxSDK$XMASendOptions;
import com.facebook.sdk.mca.MailboxSDK$XMASenderCopyOptions;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import java.util.Collection;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class HKD extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2091$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKD(Object obj, Object obj2, Object obj3, String str, String str2, int i) {
        super(1);
        this.f2091$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A03 = str;
        this.A00 = obj3;
        this.A04 = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:373:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x03b0 A[PHI: r29
      0x03b0: PHI (r29v2 boolean) = (r29v0 boolean), (r29v3 boolean) binds: [B:376:0x03ae, B:372:0x03a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x053e  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        String strA00;
        String str;
        int i2;
        String str2;
        SendTamXMAMessageParams sendTamXMAMessageParams;
        SendTamXMAMessageParams sendTamXMAMessageParams2;
        SendTamXMAMessageParams sendTamXMAMessageParams3;
        SendTamXMAMessageParams sendTamXMAMessageParams4;
        MailboxSDK$XMASendOptions mailboxSDK$XMASendOptions;
        ThreadKey threadKey;
        String str3;
        String str4;
        SendTamXMAMessageParams sendTamXMAMessageParams5;
        SendTamXMAMessageParams sendTamXMAMessageParams6;
        SendTamXMAMessageParams sendTamXMAMessageParams7;
        SendTamXMAMessageParams sendTamXMAMessageParams8;
        SendTamXMAMessageParams sendTamXMAMessageParams9;
        SendTamXMAMessageParams sendTamXMAMessageParams10;
        String str5;
        Executor executorA0E;
        Runnable ha3;
        switch (this.f2091$t) {
            case 0:
                InterfaceC36332HOh interfaceC36332HOh = (InterfaceC36332HOh) this.A00;
                String str6 = this.A04;
                AbstractC12100Xa.A0e(C24750yX.A07(EnumC266816d.A0O), (Collection) this.A01);
                interfaceC36332HOh.CYK(str6);
                return C0Es.A00;
            case 1:
                Bitmap bitmap = (Bitmap) obj;
                C24750yX.A0G(bitmap, 0);
                C32133EzX c32133EzX = (C32133EzX) this.A02;
                ((C5QQ) C273418w.A0D(c32133EzX.A03)).A0O(C5QV.A0K, ((C34173GAr) C273418w.A0D(c32133EzX.A05)).A00(bitmap, c32133EzX.A02, (Address) this.A00, C8A2.A01(this.A03), this.A04), NavigationTrigger.A03("encrypted_location_share"), "encrypted_location_share");
                executorA0E = C273418w.A0E(c32133EzX.A04);
                ha3 = new HA2((InterfaceC36416HRw) this.A01);
                executorA0E.execute(ha3);
                return C0Es.A00;
            case 2:
                Address address = (Address) obj;
                C24750yX.A0G(address, 0);
                Bitmap bitmap2 = (Bitmap) this.A01;
                C32133EzX c32133EzX2 = (C32133EzX) this.A02;
                if (bitmap2 != null) {
                    ((C5QQ) C273418w.A0D(c32133EzX2.A03)).A0O(C5QV.A0K, ((C34173GAr) C273418w.A0D(c32133EzX2.A05)).A00(bitmap2, c32133EzX2.A02, address, C8A2.A01(this.A03), this.A04), NavigationTrigger.A03("encrypted_location_share"), "encrypted_location_share");
                    executorA0E = C273418w.A0E(c32133EzX2.A04);
                    ha3 = new HA3((InterfaceC36416HRw) this.A00);
                    executorA0E.execute(ha3);
                    return C0Es.A00;
                }
                String str7 = this.A03;
                Object obj2 = this.A00;
                String str8 = this.A04;
                C34173GAr c34173GAr = (C34173GAr) C273418w.A0D(c32133EzX2.A05);
                FbUserSession fbUserSession = c32133EzX2.A02;
                HKD hkd = new HKD(obj2, c32133EzX2, address, str7, str8, 1);
                C24750yX.A0G(fbUserSession, 0);
                FbStaticMapView fbStaticMapView = new FbStaticMapView(c34173GAr.A00);
                fbStaticMapView.measure(View.MeasureSpec.makeMeasureSpec(1090, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(280, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                fbStaticMapView.layout(0, 0, 1090, 280);
                StaticMapView$StaticMapOptions staticMapView$StaticMapOptions = new StaticMapView$StaticMapOptions("msgr_xma_location_preview_e2ee");
                Location location = address.A00;
                staticMapView$StaticMapOptions.A00(location.A00, location.A01);
                staticMapView$StaticMapOptions.A0B = String.valueOf(14);
                fbStaticMapView.A05(staticMapView$StaticMapOptions);
                fbStaticMapView.A0F = new JSZ(fbUserSession, fbStaticMapView, c34173GAr, hkd);
                return C0Es.A00;
            case 3:
                Bitmap bitmap3 = (Bitmap) obj;
                GBP gbp = (GBP) this.A02;
                Message message = (Message) this.A00;
                String str9 = this.A04;
                String str10 = this.A03;
                C51R c51r = (C51R) this.A01;
                C24750yX.A0G(message, 0);
                C18O.A1L(str9, 1, c51r);
                ThreadKey threadKey2 = message.A0V;
                if (ThreadKey.A0Y(threadKey2)) {
                    i = 15;
                    if (bitmap3 == null) {
                        i = 13;
                    }
                } else {
                    i = 4;
                    if (bitmap3 == null) {
                        i = 1;
                    }
                }
                if (c51r == C51R.A9L) {
                    strA00 = AbstractC165607oQ.A1A(message.A1B, TraceFieldType.ContentType);
                } else {
                    C273418w.A0G(gbp.A02);
                    strA00 = C152377Au.A00(c51r);
                }
                String str11 = message.A1g;
                Long lA0g = str11 != null ? AbstractC18180ln.A0g(str11) : null;
                FbUserSession fbUserSession2 = gbp.A01;
                if (ECJ.A1M()) {
                    String str12 = message.A1q;
                    lA0g = str12 != null ? AbstractC18180ln.A0g(str12) : null;
                }
                String strA02 = C30277EGf.A00.A02(fbUserSession2, message);
                C273418w.A0G(gbp.A05);
                String strA13 = null;
                LoggingOption loggingOptionA01 = C112735Qb.A01(Integer.valueOf(c51r.f380id), Integer.valueOf(i), lA0g, message.A1r, null, strA00);
                ECr eCrA00 = ECr.A00(gbp, 55);
                EES ees = new EES();
                AiForwardedMetadata aiForwardedMetadata = message.A0m;
                if (aiForwardedMetadata != null) {
                    new C5WV().A6l(ees, aiForwardedMetadata);
                }
                String str13 = message.A1d;
                if (str13 != null && str13.length() != 0) {
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    try {
                        jSONObjectA15.put(AbstractC93724aA.A00(349), str13);
                    } catch (JSONException unused) {
                    }
                    String str14 = message.A1e;
                    String strA002 = AbstractC93724aA.A00(350);
                    try {
                        if (str14 == null) {
                            AbstractC93734aB.A1Z(strA002, jSONObjectA15);
                        } else {
                            jSONObjectA15.put(strA002, str14);
                        }
                    } catch (JSONException unused2) {
                    }
                    try {
                        AbstractC93734aB.A1O(ees, jSONObjectA15, "forwarded_message");
                    } catch (JSONException unused3) {
                    }
                }
                MediaResource mediaResource = (MediaResource) ECF.A1C(message.A18);
                if (mediaResource != null && (str5 = mediaResource.A0i) != null) {
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    String string = str5.toString();
                    try {
                        if (string == null) {
                            AbstractC93734aB.A1Z("alt_text", jSONObjectA152);
                        } else {
                            jSONObjectA152.put("alt_text", string);
                        }
                    } catch (JSONException unused4) {
                    }
                    try {
                        AbstractC93734aB.A1O(ees, jSONObjectA152, AbstractC93724aA.A00(394));
                    } catch (JSONException unused5) {
                    }
                }
                C113765Vi c113765Vi = new C113765Vi(ees.A00);
                String string2 = (c113765Vi.Apg() == null && c113765Vi.A02(C6HH.class, AbstractC93724aA.A00(394)) == null && c113765Vi.AYR() == null) ? null : c113765Vi.A01.toString();
                if (C24750yX.areEqual(strA00, "CONTACT_SHARE") || C24750yX.areEqual(strA00, "AI_AGENT")) {
                    MailboxSDK$XMASendOptions mailboxSDK$XMASendOptions2 = new MailboxSDK$XMASendOptions();
                    mailboxSDK$XMASendOptions2.gatingType = 0;
                    mailboxSDK$XMASendOptions2.gatingTitle = null;
                    MailboxSDK$XMASenderCopyOptions mailboxSDK$XMASenderCopyOptions = new MailboxSDK$XMASenderCopyOptions();
                    SentShareAttachment sentShareAttachment = message.A0S;
                    if (sentShareAttachment == null || (sendTamXMAMessageParams4 = sentShareAttachment.A04) == null || (str = sendTamXMAMessageParams4.A0J) == null) {
                        str = "";
                    }
                    byte[] bArrA00 = GBP.A00(str);
                    if (bArrA00.length == 0) {
                        bArrA00 = AbstractC93744aC.A1Z("no preview but will deliver", AnonymousClass062.A05);
                    }
                    mailboxSDK$XMASenderCopyOptions.previewData = bArrA00;
                    mailboxSDK$XMASenderCopyOptions.previewWidth = 200;
                    mailboxSDK$XMASenderCopyOptions.previewHeight = 200;
                    mailboxSDK$XMASenderCopyOptions.previewMimeType = "image/jpeg";
                    mailboxSDK$XMASenderCopyOptions.titleText = (sentShareAttachment == null || (sendTamXMAMessageParams3 = sentShareAttachment.A04) == null) ? null : sendTamXMAMessageParams3.A0I;
                    mailboxSDK$XMASenderCopyOptions.subtitleText = (sentShareAttachment == null || (sendTamXMAMessageParams2 = sentShareAttachment.A04) == null) ? null : sendTamXMAMessageParams2.A0L;
                    if (C24750yX.areEqual(strA00, "CONTACT_SHARE")) {
                        mailboxSDK$XMASenderCopyOptions.cta1Type = AbstractC165597oP.A00(496);
                        mailboxSDK$XMASenderCopyOptions.cta1Title = gbp.A00.getResources().getString(2132032982);
                        mailboxSDK$XMASenderCopyOptions.cta1ActionContentBlob = null;
                    }
                    mailboxSDK$XMASenderCopyOptions.cta2Type = AbstractC165597oP.A00(495);
                    mailboxSDK$XMASenderCopyOptions.cta2Title = gbp.A00.getResources().getString(2132032981);
                    if (C24750yX.areEqual(strA00, "AI_AGENT")) {
                        mailboxSDK$XMASenderCopyOptions.cta2ActionContentBlob = AnonymousClass001.A15().put("contact_type", 16).toString();
                        i2 = 3;
                    } else {
                        i2 = 1;
                    }
                    if (sentShareAttachment == null || (sendTamXMAMessageParams = sentShareAttachment.A04) == null || (str2 = sendTamXMAMessageParams.A09) == null) {
                        str2 = "";
                    }
                    C877146l c877146l = (C877146l) C273418w.A0D(gbp.A07);
                    C112785Qg c112785Qg = (C112785Qg) C273418w.A0D(gbp.A08);
                    ThreadKey threadKey3 = message.A0T;
                    if (threadKey3 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c877146l.A0Q(loggingOptionA01, null, mailboxSDK$XMASendOptions2, mailboxSDK$XMASenderCopyOptions, null, c112785Qg.A01(threadKey3), AbstractC93734aB.A13(message), str2, strA02, i2);
                } else if (C24750yX.areEqual(strA00, "AI_ACTIVITY_SHARE")) {
                    MailboxSDK$XMASendOptions mailboxSDK$XMASendOptions3 = new MailboxSDK$XMASendOptions();
                    mailboxSDK$XMASendOptions3.gatingType = 0;
                    mailboxSDK$XMASendOptions3.gatingTitle = null;
                    MailboxSDK$XMASenderCopyOptions mailboxSDK$XMASenderCopyOptions2 = new MailboxSDK$XMASenderCopyOptions();
                    SentShareAttachment sentShareAttachment2 = message.A0S;
                    if (sentShareAttachment2 == null || (sendTamXMAMessageParams10 = sentShareAttachment2.A04) == null || (str3 = sendTamXMAMessageParams10.A0J) == null) {
                        str3 = "";
                    }
                    byte[] bArrA002 = GBP.A00(str3);
                    if (bArrA002.length == 0) {
                        bArrA002 = AbstractC93744aC.A1Z("no preview but will deliver", AnonymousClass062.A05);
                    }
                    mailboxSDK$XMASenderCopyOptions2.previewData = bArrA002;
                    mailboxSDK$XMASenderCopyOptions2.previewWidth = 200;
                    mailboxSDK$XMASenderCopyOptions2.previewHeight = 200;
                    mailboxSDK$XMASenderCopyOptions2.previewMimeType = "image/jpeg";
                    mailboxSDK$XMASenderCopyOptions2.titleText = (sentShareAttachment2 == null || (sendTamXMAMessageParams9 = sentShareAttachment2.A04) == null) ? null : sendTamXMAMessageParams9.A0I;
                    mailboxSDK$XMASenderCopyOptions2.subtitleText = (sentShareAttachment2 == null || (sendTamXMAMessageParams8 = sentShareAttachment2.A04) == null) ? null : sendTamXMAMessageParams8.A0L;
                    mailboxSDK$XMASenderCopyOptions2.cta1Type = "xma_open_native";
                    mailboxSDK$XMASenderCopyOptions2.cta1Title = gbp.A00.getResources().getString(2132032981);
                    mailboxSDK$XMASenderCopyOptions2.cta1ActionUrl = (sentShareAttachment2 == null || (sendTamXMAMessageParams7 = sentShareAttachment2.A04) == null) ? null : sendTamXMAMessageParams7.A0F;
                    mailboxSDK$XMASenderCopyOptions2.cta1NativeUrl = (sentShareAttachment2 == null || (sendTamXMAMessageParams6 = sentShareAttachment2.A04) == null) ? null : sendTamXMAMessageParams6.A0F;
                    if (sentShareAttachment2 == null || (sendTamXMAMessageParams5 = sentShareAttachment2.A04) == null || (str4 = sendTamXMAMessageParams5.A09) == null) {
                        str4 = "";
                    }
                    C877146l c877146l2 = (C877146l) C273418w.A0D(gbp.A07);
                    C112785Qg c112785Qg2 = (C112785Qg) C273418w.A0D(gbp.A08);
                    ThreadKey threadKey4 = message.A0T;
                    if (threadKey4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c877146l2.A0Q(loggingOptionA01, null, mailboxSDK$XMASendOptions3, mailboxSDK$XMASenderCopyOptions2, null, c112785Qg2.A01(threadKey4), AbstractC93734aB.A13(message), str4, strA02, 18);
                } else {
                    if (str10 != null) {
                        C877146l c877146l3 = (C877146l) C273418w.A0D(gbp.A07);
                        C112785Qg c112785Qg3 = (C112785Qg) C273418w.A0D(gbp.A08);
                        ThreadKey threadKey5 = message.A0T;
                        if (threadKey5 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA01 = c112785Qg3.A01(threadKey5);
                        C112785Qg c112785Qg4 = (C112785Qg) C273418w.A0D(gbp.A08);
                        if (threadKey2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA012 = c112785Qg4.A01(threadKey2);
                        Long l = message.A1S;
                        Long lValueOf = Long.valueOf(l != null ? l.longValue() : 0L);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c877146l3, 0);
                        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
                        int iA03 = AbstractC62092re.A03(c1070751eA07, "forwardGroupWithThreadIdentifier");
                        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C35661Gxk(c1070751eA07, AbstractC1070851f.A01(loggingOptionA01), c877146l3, lValueOf, strA01, strA012, str10, string2, strA02, iA03), false), iA03);
                        c1070751eA07.addResultCallback(eCrA00);
                    } else if (threadKey2 != null) {
                        boolean z = true;
                        if (!threadKey2.A13()) {
                            z = false;
                            ThreadKey threadKey6 = message.A0T;
                            if (threadKey6 != null && threadKey6.A16()) {
                                strA13 = AbstractC93734aB.A13(message);
                            }
                            SentShareAttachment sentShareAttachment3 = message.A0S;
                            if (sentShareAttachment3 == null) {
                                mailboxSDK$XMASendOptions = null;
                                C877146l c877146l4 = (C877146l) C273418w.A0D(gbp.A07);
                                C112785Qg c112785Qg5 = (C112785Qg) C273418w.A0D(gbp.A08);
                                threadKey = message.A0T;
                                if (threadKey != null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String strA013 = c112785Qg5.A01(threadKey);
                                C112785Qg c112785Qg6 = (C112785Qg) C273418w.A0D(gbp.A08);
                                if (threadKey2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String strA014 = c112785Qg6.A01(threadKey2);
                                Long l2 = message.A1S;
                                c877146l4.A0U(loggingOptionA01, mailboxSDK$XMASendOptions, Long.valueOf(l2 != null ? l2.longValue() : 0L), strA013, strA014, str9, strA02, strA13, string2, bitmap3 != null ? bitmap3.getNinePatchChunk() : null, z, false).A00(eCrA00);
                            } else {
                                Bundle bundle = sentShareAttachment3.A00;
                                String string3 = bundle != null ? bundle.getString(AbstractC93724aA.A00(1565)) : null;
                                Bundle bundle2 = sentShareAttachment3.A00;
                                String string4 = bundle2 != null ? bundle2.getString(C18M.A00(568)) : null;
                                if (string3 != null && string3.length() != 0 && string4 != null && string4.length() != 0) {
                                    mailboxSDK$XMASendOptions = new MailboxSDK$XMASendOptions();
                                    mailboxSDK$XMASendOptions.gatingType = 0;
                                    mailboxSDK$XMASendOptions.signedXmaValidationDataclass = string4;
                                    mailboxSDK$XMASendOptions.signedXmaDataclass = string3;
                                }
                                C877146l c877146l42 = (C877146l) C273418w.A0D(gbp.A07);
                                C112785Qg c112785Qg52 = (C112785Qg) C273418w.A0D(gbp.A08);
                                threadKey = message.A0T;
                                if (threadKey != null) {
                                }
                            }
                        }
                    }
                }
                return C0Es.A00;
            default:
                View view = (View) obj;
                C24750yX.A0G(view, 0);
                C41681s6 c41681s6 = (C41681s6) this.A00;
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                String str15 = this.A03;
                String str16 = this.A04;
                GJf gJf = GJf.A00;
                Context contextA00 = C41681s6.A00(c41681s6);
                C18P.A1J(fbUserSession3, str15);
                Uri uriA04 = null;
                try {
                    uriA04 = C0C4.A04(str15);
                } catch (SecurityException | UnsupportedOperationException unused6) {
                }
                gJf.A00(contextA00, uriA04, view, fbUserSession3, str16);
                return C0Es.A00;
        }
    }
}
