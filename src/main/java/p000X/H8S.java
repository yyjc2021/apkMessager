package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.bitmaps.exceptions.ImageResizingException;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.groups.create.dialog.CreateGroupWithoutBlockersDialog;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.Calendar;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class H8S implements C4LW {

    /* renamed from: $t */
    public final int f2038$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    @NeverInline
    public H8S(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f2038$t = i;
        this.A00 = obj4;
        this.A03 = obj2;
        this.A04 = obj5;
        this.A01 = obj;
        this.A02 = obj3;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C30333EIp c30333EIpA03;
        Object obj;
        Integer num;
        switch (this.f2038$t) {
            case 0:
                ((C182398i9) this.A00).A01 = false;
                C18960nH.A0E("GroupCreateFailureWithCantMessageUsersHandler", "Fail to load cantMessageUsers for group create in thread view.");
                return;
            case 1:
                C24750yX.A0G(th, 0);
                C117395fU c117395fU = (C117395fU) this.A04;
                C104134tx c104134tx = c117395fU.A04;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                MediaResource mediaResource = (MediaResource) this.A03;
                c104134tx.A06(mediaResource.A10, th);
                if ((th instanceof ServiceException) && ((ServiceException) th).errorCode == EnumC37701k2.SEGMENTED_TRANSCODE_ERROR) {
                    H9G h9g = (H9G) this.A00;
                    ((C117495fe) AbstractC29061Hl.A06(fbUserSession, 132626)).A01(GLD.A00(mediaResource));
                    c117395fU.A00(fbUserSession, h9g, mediaResource);
                    return;
                }
                if (C183888l0.A01(mediaResource)) {
                    c117395fU.A06.A09(mediaResource);
                }
                if (C117275fI.A00(fbUserSession, mediaResource).A03 != C0RG.A0N) {
                    C18960nH.A09(C117395fU.class, "MediaResource upload failed: %s", th, mediaResource.A0G);
                    boolean z = th instanceof CancellationException;
                    C117295fK c117295fK = c117395fU.A05;
                    if (z) {
                        c117295fK.A08(fbUserSession, mediaResource, th);
                    } else {
                        c117295fK.A09(fbUserSession, mediaResource, th);
                    }
                    c30333EIpA03 = c117395fU.A06.A03(fbUserSession, mediaResource, null, th);
                    c117395fU.A00.Cur(AnonymousClass001.A08(AbstractC93724aA.A00(74)));
                    obj = this.A02;
                    break;
                } else {
                    return;
                }
                break;
            case 2:
                C117475fc c117475fc = (C117475fc) this.A00;
                C104134tx c104134tx2 = c117475fc.A0A;
                FbUserSession fbUserSession2 = (FbUserSession) this.A03;
                MediaResource mediaResource2 = (MediaResource) this.A01;
                String str = mediaResource2.A10;
                c104134tx2.A06(str, th);
                String str2 = null;
                if ((th instanceof RuntimeException) && (th.getCause() instanceof ImageResizingException)) {
                    C117295fK c117295fK2 = c117475fc.A0I;
                    C7Qi c7Qi = (C7Qi) c117295fK2.A00.AsH(GC9.A00(mediaResource2));
                    if (c7Qi != null) {
                        c7Qi.A01.A0E(AbstractC93724aA.A00(1158), AbstractC156087Tu.A00(th.toString()));
                    }
                    H9G h9g2 = (H9G) this.A02;
                    MFN mfn = h9g2.mUploadType;
                    String str3 = h9g2.mNamespace;
                    String str4 = h9g2.mExpectedResponseDataKey;
                    boolean z2 = h9g2.mSendMessageByServer;
                    String str5 = h9g2.mAttachmentCaption;
                    H9G h9g3 = new H9G();
                    h9g3.mUploadType = mfn;
                    h9g3.mNamespace = str3;
                    h9g3.mExpectedResponseDataKey = str4;
                    h9g3.mSendMessageByServer = z2;
                    h9g3.mAttachmentCaption = str5;
                    h9g3.mUploadOriginalMedia = true;
                    h9g3.mApiParams = AnonymousClass001.A0w();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c117475fc.A0G.A01(GLD.A00(mediaResource2));
                    c117475fc.A02(h9g3, mediaResource2);
                    return;
                }
                if (C183888l0.A01(mediaResource2)) {
                    c117475fc.A0J.A09(mediaResource2);
                }
                if (!C117275fI.A00(fbUserSession2, mediaResource2).A03.equals(C0RG.A0N)) {
                    C18960nH.A09(C117475fc.class, "MediaResource upload failed: %s", th, mediaResource2.A0G);
                    boolean z3 = th instanceof CancellationException;
                    C117295fK c117295fK3 = c117475fc.A0I;
                    if (z3) {
                        c117295fK3.A08(fbUserSession2, mediaResource2, th);
                        str2 = str;
                    } else {
                        c117295fK3.A09(fbUserSession2, mediaResource2, th);
                    }
                    GLD gldA00 = GLD.A00(mediaResource2);
                    C117495fe c117495fe = c117475fc.A0G;
                    C30333EIp c30333EIpA00 = c117495fe.A00(gldA00);
                    if (c30333EIpA00 == null) {
                        C18N.A0I(c117475fc.A05).DBI(AbstractC93724aA.A00(781), AbstractC93724aA.A00(796));
                        num = C0RG.A0Y;
                    } else {
                        num = c30333EIpA00.A02;
                    }
                    C24750yX.A0G(num, 0);
                    c30333EIpA03 = new C30333EIp(null, null, C0RG.A0Y, num, str2, th);
                    c117495fe.A02(gldA00, c30333EIpA03);
                    c117475fc.A0J.A06();
                    c117475fc.A04.Cur(AnonymousClass001.A08(AbstractC93724aA.A00(74)));
                    obj = this.A04;
                    break;
                } else {
                    return;
                }
            case 3:
                C24750yX.A0G(th, 0);
                C117455fa c117455fa = (C117455fa) this.A04;
                C104134tx c104134tx3 = (C104134tx) C273418w.A0D(c117455fa.A02);
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                MediaResource mediaResource3 = (MediaResource) this.A03;
                String str6 = mediaResource3.A10;
                c104134tx3.A06(str6, th);
                C117455fa.A02(c117455fa).A02(th.getMessage(), str6);
                if ((th instanceof ServiceException) && ((ServiceException) th).errorCode == EnumC37701k2.SEGMENTED_TRANSCODE_ERROR) {
                    H9G h9g4 = (H9G) this.A00;
                    ((C117495fe) C273418w.A0D(c117455fa.A09)).A01(GLD.A00(mediaResource3));
                    c117455fa.A05(h9g4, mediaResource3);
                    return;
                }
                if (C183888l0.A01(mediaResource3)) {
                    C117455fa.A01(c117455fa).A09(mediaResource3);
                }
                C117455fa.A01(c117455fa);
                if (C117275fI.A00(fbUserSession3, mediaResource3).A03 != C0RG.A0N) {
                    C18960nH.A09(C117455fa.class, "MediaResource upload failed: %s", th, mediaResource3.A0G);
                    boolean z4 = th instanceof CancellationException;
                    C117295fK c117295fK4 = (C117295fK) C273418w.A0D(c117455fa.A0B);
                    if (z4) {
                        c117295fK4.A08(fbUserSession3, mediaResource3, th);
                    } else {
                        c117295fK4.A09(fbUserSession3, mediaResource3, th);
                        str6 = null;
                    }
                    c30333EIpA03 = C117455fa.A01(c117455fa).A03(fbUserSession3, mediaResource3, str6, th);
                    ((C49Y) C273418w.A0D(c117455fa.A04)).Cur(AnonymousClass001.A08(AbstractC93724aA.A00(74)));
                    obj = this.A02;
                    break;
                } else {
                    return;
                }
                break;
            default:
                return;
        }
        ECF.A1Z(obj, c30333EIpA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d8 A[PHI: r8
      0x00d8: PHI (r8v3 boolean) = (r8v2 boolean), (r8v6 boolean), (r8v6 boolean), (r8v6 boolean) binds: [B:30:0x00d4, B:14:0x0038, B:16:0x0046, B:18:0x0051] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        MediaUploadResult mediaUploadResult;
        MediaResource mediaResource;
        C117275fI c117275fIA01;
        FbUserSession fbUserSession;
        Object obj2;
        boolean booleanValue;
        boolean booleanValue2;
        HT4 ht4;
        HT4 ht4A0J;
        TreeJNI treeJNIA0O;
        HT4 ht4A0J2;
        TreeJNI treeJNIA0O2;
        HT4 ht42;
        HT4 ht4A0J3;
        TreeJNI treeJNIA0O3;
        switch (this.f2038$t) {
            case 0:
                ImmutableList immutableList = (ImmutableList) obj;
                C182398i9 c182398i9 = (C182398i9) this.A00;
                c182398i9.A01 = false;
                C0X0 c0x0 = (C0X0) this.A03;
                ThreadSummary threadSummary = (ThreadSummary) this.A04;
                Context context = (Context) this.A01;
                FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                if (immutableList != null && !immutableList.isEmpty()) {
                    CreateGroupWithoutBlockersDialog.A06(c0x0, new C35129Gl4(context, fbUserSession2, c182398i9, threadSummary), immutableList);
                    break;
                }
                break;
            case 1:
                mediaUploadResult = (MediaUploadResult) obj;
                if (mediaUploadResult != null) {
                    mediaResource = (MediaResource) this.A03;
                    C117395fU c117395fU = (C117395fU) this.A04;
                    c117395fU.A07.A01(mediaResource);
                    c117275fIA01 = c117395fU.A06;
                    fbUserSession = (FbUserSession) this.A01;
                    obj2 = this.A02;
                    c117275fIA01.A0A(fbUserSession, mediaResource, mediaUploadResult, (SettableFuture) obj2);
                    break;
                } else {
                    onFailure(AnonymousClass001.A0P("MediaUploadResult is null"));
                    break;
                }
            case 2:
                mediaUploadResult = (MediaUploadResult) obj;
                mediaResource = (MediaResource) this.A01;
                C117475fc c117475fc = (C117475fc) this.A00;
                c117475fc.A0K.A01(mediaResource);
                c117275fIA01 = c117475fc.A0J;
                fbUserSession = (FbUserSession) this.A03;
                obj2 = this.A04;
                c117275fIA01.A0A(fbUserSession, mediaResource, mediaUploadResult, (SettableFuture) obj2);
                break;
            case 3:
                mediaUploadResult = (MediaUploadResult) obj;
                C24750yX.A0G(mediaUploadResult, 0);
                mediaResource = (MediaResource) this.A03;
                C117455fa c117455fa = (C117455fa) this.A04;
                ((C117365fR) C273418w.A0D(c117455fa.A05)).A01(mediaResource);
                C105094wT c105094wTA00 = C117455fa.A00(c117455fa);
                String strA01 = c105094wTA00.A01(4, mediaResource.A10);
                if (strA01 != null) {
                    if (mediaUploadResult.A0B) {
                        c105094wTA00.A06(strA01, null, 4, 1167);
                    }
                    Long lA0l = C18N.A0l(mediaResource.A04);
                    Long lA0l2 = C18N.A0l(mediaResource.A00);
                    Long lA0l3 = C18N.A0l(mediaUploadResult.A02);
                    Long lA0l4 = C18N.A0l(mediaUploadResult.A01);
                    Long lA0Z = C18O.A0Z();
                    ImmutableList immutableListM420of = ImmutableList.m420of((Object) lA0l, (Object) lA0l2, (Object) lA0l3, (Object) lA0l4, (Object) lA0Z, (Object) C18N.A0l(mediaUploadResult.A04), (Object) Long.valueOf((long) mediaUploadResult.A00), (Object) lA0Z, (Object) Long.valueOf(mediaResource.A07), (Object) Long.valueOf(mediaUploadResult.A05));
                    C24750yX.A0C(immutableListM420of);
                    c105094wTA00.A06(strA01, immutableListM420of, 4, 1148);
                }
                c117275fIA01 = C117455fa.A01(c117455fa);
                fbUserSession = (FbUserSession) this.A01;
                obj2 = this.A02;
                c117275fIA01.A0A(fbUserSession, mediaResource, mediaUploadResult, (SettableFuture) obj2);
                break;
            default:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                boolean booleanValue3 = false;
                if (abstractC1519679d == null || (ht42 = (HT4) abstractC1519679d.A03) == null || (ht4A0J3 = C18N.A0J(ht42, C31407Em8.class, -708702006, 1367900)) == null || (treeJNIA0O3 = ht4A0J3.A0O(C31406Em7.class, -1300713827)) == null) {
                    booleanValue = false;
                    if (abstractC1519679d == null) {
                        booleanValue2 = false;
                        if (abstractC1519679d != null) {
                            ht4 = (HT4) abstractC1519679d.A03;
                            if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C31407Em8.class, -708702006, 1367900)) != null && (treeJNIA0O = ht4A0J.A0O(C31406Em7.class, -1300713827)) != null) {
                                booleanValue3 = treeJNIA0O.getBooleanValue(-1216480105);
                            }
                        }
                    }
                    C0M4 c0m4 = ((C27175Cq6) this.A04).A00.A00;
                    C18N.A1I(C18P.A0U(c0m4), (C28051Cd) this.A02, booleanValue);
                    C18N.A1I(C18P.A0U(c0m4), (C28051Cd) this.A03, booleanValue2);
                    C48c c48cA0U = C18P.A0U(c0m4);
                    c48cA0U.CkF((C28051Cd) this.A01, String.valueOf(Calendar.getInstance().get(6)));
                    c48cA0U.commit();
                    C18N.A1I(C18P.A0U(c0m4), AbstractC93744aC.A0N(C28061Ce.A01, AbstractC28041Cc.A0A, "has_nido_functionality", ((FbUserSessionImpl) ((FbUserSession) this.A00)).A02), booleanValue3);
                    break;
                } else {
                    booleanValue = treeJNIA0O3.getBooleanValue(1869081615);
                }
                HT4 ht43 = (HT4) abstractC1519679d.A03;
                if (ht43 != null && (ht4A0J2 = C18N.A0J(ht43, C31407Em8.class, -708702006, 1367900)) != null && (treeJNIA0O2 = ht4A0J2.A0O(C31406Em7.class, -1300713827)) != null) {
                    booleanValue2 = treeJNIA0O2.getBooleanValue(2087901169);
                }
                ht4 = (HT4) abstractC1519679d.A03;
                if (ht4 != null) {
                    booleanValue3 = treeJNIA0O.getBooleanValue(-1216480105);
                }
                C0M4 c0m42 = ((C27175Cq6) this.A04).A00.A00;
                C18N.A1I(C18P.A0U(c0m42), (C28051Cd) this.A02, booleanValue);
                C18N.A1I(C18P.A0U(c0m42), (C28051Cd) this.A03, booleanValue2);
                C48c c48cA0U2 = C18P.A0U(c0m42);
                c48cA0U2.CkF((C28051Cd) this.A01, String.valueOf(Calendar.getInstance().get(6)));
                c48cA0U2.commit();
                C18N.A1I(C18P.A0U(c0m42), AbstractC93744aC.A0N(C28061Ce.A01, AbstractC28041Cc.A0A, "has_nido_functionality", ((FbUserSessionImpl) ((FbUserSession) this.A00)).A02), booleanValue3);
                break;
        }
    }
}
