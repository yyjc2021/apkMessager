package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes11.dex */
public final class Rz1 implements MailboxCallback {

    /* renamed from: $t */
    public final int f3268$t;
    public final long A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public Rz1(int i, long j, Object obj, Object obj2) {
        this.f3268$t = i;
        this.A01 = obj;
        this.A02 = obj2;
        this.A00 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x000e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0032  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object objA0R;
        MailboxFeature.DbConnectionResolutionCallback c187168rJ;
        String strA00;
        String str;
        Mailbox mailbox2;
        MailboxFutureImpl mailboxFutureImpl2;
        Object mailboxNullable;
        MailboxFeature.DbConnectionResolutionCallback c56231Ryf;
        String str2;
        String str3;
        Mailbox mailbox3;
        MailboxFutureImpl mailboxFutureImpl3;
        int i;
        boolean z;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA00;
        String str4;
        String str5;
        Mailbox mailbox4;
        MailboxFutureImpl mailboxFutureImpl4;
        MailboxNullable mailboxNullableA0R;
        C56229Ryd c56229RydA00;
        String str6;
        String str7;
        InterfaceC60077U6p interfaceC60077U6p;
        InterfaceC60078U6q interfaceC60078U6q;
        switch (this.f3268$t) {
            case 0:
                MailboxFutureImpl mailboxFutureImpl5 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R2 = AbstractC165617oR.A0R();
                C56231Ryf c56231RyfA00 = C56231Ryf.A00(this, 0);
                L7B l7b = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl5, mailboxNullableA0R2, 0, 1, "MCAMailboxAdvancedCryptoTransport", "ActFetchThreadEphemeral", c56231RyfA00);
                break;
            case 1:
                MailboxFutureImpl mailboxFutureImpl6 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullable2 = new MailboxNullable(null);
                C56231Ryf c56231Ryf2 = new C56231Ryf(this, 1);
                L7B l7b2 = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl6, mailboxNullable2, 0, 1, "MCAMailboxAdvancedCryptoTransport", "ActFetchThreadIdDeprecatedDoNotUse", c56231Ryf2);
                break;
            case 2:
                MailboxFutureImpl mailboxFutureImpl7 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullableA0R3 = AbstractC165617oR.A0R();
                C56231Ryf c56231RyfA002 = C56231Ryf.A00(this, 7);
                L7B l7b3 = C1XD.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl7, mailboxNullableA0R3, 0, 1, "MCAMailboxAdvancedCryptoTransport", "ACTFetchFullMetadataByAttachmentPk", c56231RyfA002);
                break;
            case 3:
                MailboxFutureImpl mailboxFutureImpl8 = (MailboxFutureImpl) this.A02;
                MailboxNullable mailboxNullable3 = new MailboxNullable(null);
                C56231Ryf c56231Ryf3 = new C56231Ryf(this, 23);
                L7B l7b4 = C183378k1.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl8, mailboxNullable3, 0, 0, "MCAMailboxBMOPBuyerViewFeatureCapabilities", "GetBmopBuyerViewFeatureCapabilities", c56231Ryf3);
                break;
            case 4:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c187168rJ = new C187168rJ(this, 2);
                strA00 = "MCAMailboxBusinessFeedback";
                str = "AttachmentBusinessFeedback";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, strA00, str, c187168rJ);
                break;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c187168rJ = C56231Ryf.A00(this, 42);
                strA00 = AbstractC22351AkC.A00(334);
                str = "FetchColorFilterSetting";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, strA00, str, c187168rJ);
                break;
            case 6:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                mailboxNullable = new MailboxNullable(null);
                c56231Ryf = new C56231Ryf(this, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                str2 = "MCAMailboxCutover";
                str3 = "CutoverCopyMessagesIfNeededFromThreadPk";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullable, 0, 1, str2, str3, c56231Ryf);
                break;
            case 7:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c187168rJ = C56231Ryf.A00(this, 121);
                strA00 = "MCAMailboxCutover";
                str = "CutoverFetchArmadilloThreadIdFromOpenThreadId";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, strA00, str, c187168rJ);
                break;
            case 8:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = new MailboxNullable(null);
                c187168rJ = new C56231Ryf(this, 122);
                strA00 = "MCAMailboxCutover";
                str = "CutoverFetchOpenThreadIdFromArmadilloThreadId";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, strA00, str, c187168rJ);
                break;
            case 9:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                mailboxNullable = new MailboxNullable(null);
                c56231Ryf = new C56231Ryf(this, 124);
                str2 = "MCAMailboxCutover";
                str3 = "CutoverFetchThreadPkFromOpenThreadId";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullable, 0, 1, str2, str3, c56231Ryf);
                break;
            case 10:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                mailboxNullable = new C174018An();
                c56231Ryf = C56231Ryf.A00(this, 145);
                str2 = "MCAMailboxInThreadBanner";
                str3 = "FetchInThreadBannerImpressionData";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullable, 0, 1, str2, str3, c56231Ryf);
                break;
            case 11:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 148);
                str4 = "MCAMailboxInThreadBanner";
                str5 = "InThreadBannerDismissBannersWithCtaId";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str4, str5, dbConnectionResolutionCallbackA00);
                break;
            case 12:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, MapboxConstants.ANIMATION_DURATION_SHORT);
                str4 = "MCAMailboxInThreadBanner";
                str5 = "InThreadBannerRecordBannerDismissActivity";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str4, str5, dbConnectionResolutionCallbackA00);
                break;
            case 13:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 151);
                str4 = "MCAMailboxInThreadBanner";
                str5 = "InThreadBannerRecordBannerImpression";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str4, str5, dbConnectionResolutionCallbackA00);
                break;
            case 14:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 152);
                str4 = "MCAMailboxInThreadBanner";
                str5 = "FetchBanners";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str4, str5, dbConnectionResolutionCallbackA00);
                break;
            case 15:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56231Ryf.A00(this, 153);
                str4 = "MCAMailboxInThreadBanner";
                str5 = "ExecuteCTA";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str4, str5, dbConnectionResolutionCallbackA00);
                break;
            case 16:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, AbstractC165617oR.A0R(), 0, 0, "MCAMailboxLocationSharing", "GetLiveLocationSessions", C56229Ryd.A00(this, 0));
                break;
            case 17:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c187168rJ = C56229Ryd.A00(this, 1);
                strA00 = "MCAMailboxLocationSharing";
                str = "GetLiveLocationSharers";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, strA00, str, c187168rJ);
                break;
            case 18:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 3);
                str4 = "MCAMailboxLocationSharing";
                str5 = "LocationSharingDeleteClientLiveLocationSession";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str4, str5, dbConnectionResolutionCallbackA00);
                break;
            case 19:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = new TDZ();
                c187168rJ = C56229Ryd.A00(this, 39);
                strA00 = "MCAMailboxODDetectionPersistentStoreCQL";
                str = "RetrieveSafetyCheckReviewData";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, strA00, str, c187168rJ);
                break;
            case 20:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 40);
                str4 = "MCAMailboxODDetectionPersistentStoreCQL";
                str5 = "UpdateSafetyCheckBannerDismiss";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str4, str5, dbConnectionResolutionCallbackA00);
                break;
            case 21:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = AbstractC165617oR.A0R();
                c187168rJ = C56229Ryd.A00(this, 41);
                strA00 = "MCAMailboxODDetectionPersistentStoreCQL";
                str = "ShouldShowTopOfComposerSafetyCheckBanner";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, strA00, str, c187168rJ);
                break;
            case 22:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 77);
                str4 = "MCAMailboxPushNotifications";
                str5 = "RemoveDisplayedNotifications";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str4, str5, dbConnectionResolutionCallbackA00);
                break;
            case 23:
                mailbox2 = (Mailbox) obj;
                mailboxFutureImpl2 = (MailboxFutureImpl) this.A02;
                mailboxNullable = AbstractC165617oR.A0R();
                c56231Ryf = C56229Ryd.A00(this, 78);
                str2 = "MCAMailboxPushNotifications";
                str3 = "RemoveNotifications";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox2, mailboxFutureImpl2, mailboxNullable, 0, 1, str2, str3, c56231Ryf);
                break;
            case 24:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56229Ryd.A00(this, 107);
                str4 = "MCAMailboxSharedAlbum";
                str5 = "GetSharedAlbumContributionFromID";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str4, str5, dbConnectionResolutionCallbackA00);
                break;
            case 25:
                mailbox4 = (Mailbox) obj;
                mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 112);
                str6 = "MCAMailboxShim";
                str7 = "SHIMContactsGetPk";
                L7B l7b5 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox4, mailboxFutureImpl4, mailboxNullableA0R, 0, 0, str6, str7, c56229RydA00);
                break;
            case 26:
                mailbox4 = (Mailbox) obj;
                mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 118);
                str6 = "MCAMailboxShim";
                str7 = "SHIMThreadsGetMetadataThreadBindings";
                L7B l7b52 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox4, mailboxFutureImpl4, mailboxNullableA0R, 0, 0, str6, str7, c56229RydA00);
                break;
            case 27:
                mailbox4 = (Mailbox) obj;
                mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = new MailboxNullable(null);
                c56229RydA00 = new C56229Ryd(this, 119);
                str6 = "MCAMailboxShim";
                str7 = "SHIMThreadsGetJIDFromPk";
                L7B l7b522 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox4, mailboxFutureImpl4, mailboxNullableA0R, 0, 0, str6, str7, c56229RydA00);
                break;
            case 28:
                mailbox4 = (Mailbox) obj;
                mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
                str6 = "MCAMailboxShim";
                str7 = "SHIMThreadsGetThreadFBIDFromPk";
                L7B l7b5222 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox4, mailboxFutureImpl4, mailboxNullableA0R, 0, 0, str6, str7, c56229RydA00);
                break;
            case 29:
                mailbox4 = (Mailbox) obj;
                mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 121);
                str6 = "MCAMailboxShim";
                str7 = "SHIMThreadsGetThreadPkFromFBID";
                L7B l7b52222 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox4, mailboxFutureImpl4, mailboxNullableA0R, 0, 0, str6, str7, c56229RydA00);
                break;
            case 30:
                mailbox4 = (Mailbox) obj;
                mailboxFutureImpl4 = (MailboxFutureImpl) this.A02;
                mailboxNullableA0R = AbstractC165617oR.A0R();
                c56229RydA00 = C56229Ryd.A00(this, 122);
                str6 = "MCAMailboxShim";
                str7 = "SHIMThreadsGetThreadPkFromJID";
                L7B l7b522222 = C112715Pz.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox4, mailboxFutureImpl4, mailboxNullableA0R, 0, 0, str6, str7, c56229RydA00);
                break;
            case 31:
                mailbox3 = (Mailbox) obj;
                mailboxFutureImpl3 = (MailboxFutureImpl) this.A02;
                i = 0;
                z = false;
                dbConnectionResolutionCallbackA00 = C56230Rye.A00(this, 34);
                str4 = "MCAMailboxThreadCapability";
                str5 = "IssueThreadCapabilityPointQuery";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox3, mailboxFutureImpl3, z, i, 1, str4, str5, dbConnectionResolutionCallbackA00);
                break;
            case 32:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                objA0R = new MailboxNullable(null);
                c187168rJ = new C56230Rye(this, 43);
                strA00 = "MCAMailboxTypingIndicator";
                str = "TypingIndicatorListByThread";
                MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, objA0R, 0, 0, strA00, str, c187168rJ);
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                interfaceC60077U6p = (SK7) AbstractC22359AkK.A0z(obj);
                if (interfaceC60077U6p == null) {
                    C146516sh.A00(interfaceC60077U6p, (C146516sh) this.A02, (SettableFuture) this.A01, this.A00);
                    break;
                }
                break;
            case 34:
                interfaceC60078U6q = (SK9) AbstractC22359AkK.A0z(obj);
                if (interfaceC60078U6q == null) {
                    C146516sh.A01(interfaceC60078U6q, (C146516sh) this.A02, (SettableFuture) this.A01, this.A00);
                    break;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                interfaceC60077U6p = (SK8) AbstractC22359AkK.A0z(obj);
                if (interfaceC60077U6p == null) {
                }
                break;
            default:
                interfaceC60078U6q = (SKA) AbstractC22359AkK.A0z(obj);
                if (interfaceC60078U6q == null) {
                }
                break;
        }
    }

    public Rz1(C131266Fs c131266Fs, MailboxFutureImpl mailboxFutureImpl, int i, long j) {
        this.f3268$t = i;
        this.A01 = c131266Fs;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
    }

    public Rz1(C140226hG c140226hG, MailboxFutureImpl mailboxFutureImpl, int i, long j) {
        this.f3268$t = i;
        this.A01 = c140226hG;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
    }

    @NeverInline
    public Rz1(MailboxFutureImpl mailboxFutureImpl, CB5 cb5, int i, long j) {
        this.f3268$t = i;
        this.A01 = cb5;
        this.A02 = mailboxFutureImpl;
        this.A00 = j;
    }
}
