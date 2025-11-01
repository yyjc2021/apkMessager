package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.encryptedbackups.networkverification.viewdata.NetworkVerificationViewData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatParams;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.God */
/* loaded from: classes7.dex */
public final class C35244God implements InterfaceC30118E9e {

    /* renamed from: $t */
    public final int f1893$t;
    public final Object A00;

    public C35244God(Object obj, int i) {
        this.f1893$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:1010:0x0bcc A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1030:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:534:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:624:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:687:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:775:0x0737 A[LOOP:3: B:773:0x0731->B:775:0x0737, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:793:0x079f  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:836:0x085e A[PHI: r1 r4 r8 r9 r21 r28
      0x085e: PHI (r1v103 long) = (r1v56 long), (r1v132 long) binds: [B:810:0x07f9, B:712:0x05fb] A[DONT_GENERATE, DONT_INLINE]
      0x085e: PHI (r4v20 X.GbV) = (r4v14 X.GbV), (r4v41 X.GbV) binds: [B:810:0x07f9, B:712:0x05fb] A[DONT_GENERATE, DONT_INLINE]
      0x085e: PHI (r8v13 com.facebook.auth.usersession.FbUserSession) = (r8v8 com.facebook.auth.usersession.FbUserSession), (r8v22 com.facebook.auth.usersession.FbUserSession) binds: [B:810:0x07f9, B:712:0x05fb] A[DONT_GENERATE, DONT_INLINE]
      0x085e: PHI (r9v15 X.G9M) = (r9v5 X.G9M), (r9v20 X.G9M) binds: [B:810:0x07f9, B:712:0x05fb] A[DONT_GENERATE, DONT_INLINE]
      0x085e: PHI (r21v6 android.content.Context) = (r21v2 android.content.Context), (r21v9 android.content.Context) binds: [B:810:0x07f9, B:712:0x05fb] A[DONT_GENERATE, DONT_INLINE]
      0x085e: PHI (r28v6 java.util.List) = (r28v2 java.util.List), (r28v8 java.util.List) binds: [B:810:0x07f9, B:712:0x05fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:840:0x088d A[PHI: r8
      0x088d: PHI (r8v14 java.lang.Integer) = (r8v6 java.lang.Integer), (r8v20 java.lang.Integer) binds: [B:820:0x0811, B:694:0x05cb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:882:0x097a  */
    /* JADX WARN: Removed duplicated region for block: B:886:0x0989  */
    /* JADX WARN: Removed duplicated region for block: B:889:0x0991  */
    /* JADX WARN: Removed duplicated region for block: B:898:0x09b7  */
    /* JADX WARN: Removed duplicated region for block: B:911:0x09e9  */
    /* JADX WARN: Removed duplicated region for block: B:922:0x0a1c  */
    /* JADX WARN: Removed duplicated region for block: B:933:0x0a4d  */
    /* JADX WARN: Removed duplicated region for block: B:966:0x0aa6  */
    @Override // p000X.InterfaceC30118E9e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C5q() {
        View view;
        int i;
        String strA0x;
        C34558GbV c34558GbV;
        ThreadKey threadKey;
        Integer num;
        Context context;
        long j;
        List listA17;
        List listA0m;
        String strA04;
        CLR clrA05;
        G9M g9m;
        FbUserSession fbUserSession;
        C35454GsY c35454GsY;
        String str;
        ArrayList arrayList;
        Map map;
        G9M g9m2;
        FbUserSession fbUserSession2;
        C34558GbV c34558GbV2;
        List listSubList;
        Iterator it;
        GCU gcu;
        FbUserSession fbUserSession3;
        long j2;
        CLR clrA052;
        int i2;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm;
        MailboxFutureImpl mailboxFutureImplA06;
        MailboxCallback c59062Thb;
        G9O g9o;
        String str2;
        C23061AwO c23061AwOA04;
        String str3;
        ImmutableList immutableList;
        int i3;
        String strA00;
        FbUserSession fbUserSession4;
        switch (this.f1893$t) {
            case 0:
                C30604EVu c30604EVu = (C30604EVu) this.A00;
                int i4 = C30604EVu.A0e;
                C34558GbV c34558GbV3 = c30604EVu.A05;
                String str4 = "viewDataModel";
                if (c34558GbV3 != null) {
                    if (c34558GbV3.A0t) {
                        GLJ glj = c30604EVu.A08;
                        if (glj == null) {
                            str4 = "impressionItemAccumulator";
                        } else {
                            glj.A03(false);
                            C34558GbV c34558GbV4 = c30604EVu.A05;
                            if (c34558GbV4 != null) {
                                List listA0m2 = AbstractC12100Xa.A0m(c34558GbV4.A0m.keySet());
                                ArrayList arrayListA1S = AnonymousClass177.A1S(listA0m2);
                                Iterator it2 = listA0m2.iterator();
                                while (it2.hasNext()) {
                                    C18N.A1R(arrayListA1S, Long.parseLong(AnonymousClass001.A0h(it2)));
                                }
                                C34558GbV c34558GbV5 = c30604EVu.A05;
                                if (c34558GbV5 != null) {
                                    Integer num2 = c34558GbV5.A0V;
                                    Integer num3 = C0RG.A00;
                                    String str5 = num2 == num3 ? c34558GbV5.A01 == AbstractC33026Fie.A00(num3) ? "direct_invite_sheet" : "community_direct_invite_sheet" : "suggested_group_members_list";
                                    int i5 = c34558GbV5.A01;
                                    int iA00 = AbstractC33026Fie.A00(num3);
                                    if (i5 == iA00 || i5 == AbstractC33026Fie.A00(C0RG.A0C)) {
                                        ThreadKey threadKey2 = c34558GbV5.A0O;
                                        if (threadKey2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        strA0x = AbstractC22353AkE.A0x(threadKey2);
                                    } else {
                                        strA0x = null;
                                    }
                                    String strValueOf = String.valueOf(c34558GbV5.A02);
                                    String str6 = c34558GbV5.A0b;
                                    String str7 = i5 == iA00 ? "send_direct_invite" : "send_community_direct_invite";
                                    String str8 = c34558GbV5.A05().parentSurface;
                                    C34558GbV c34558GbV6 = c30604EVu.A05;
                                    if (c34558GbV6 != null) {
                                        C03R c03rA17 = C18N.A17("search_session_id", c34558GbV6.A07());
                                        C34558GbV c34558GbV7 = c30604EVu.A05;
                                        if (c34558GbV7 != null) {
                                            CommunityMessagingLoggerModel communityMessagingLoggerModel = new CommunityMessagingLoggerModel(null, null, strValueOf, str6, strA0x, null, AbstractC22351AkC.A00(733), str5, str7, str8, null, AbstractC93754aD.A0y("receiver_count", String.valueOf(c34558GbV7.A0m.size()), c03rA17));
                                            if (str5.equals("suggested_group_members_list")) {
                                                C34558GbV c34558GbV8 = c30604EVu.A05;
                                                if (c34558GbV8 != null) {
                                                    String str9 = c34558GbV8.A0f;
                                                    if (str9.length() > 0) {
                                                        communityMessagingLoggerModel.A02 = C18O.A0x("preset_type", str9);
                                                    }
                                                    AbstractC22357AkI.A0S(c30604EVu.A0I).A03(communityMessagingLoggerModel);
                                                    C30604EVu.A0I(c30604EVu, true);
                                                    c34558GbV = c30604EVu.A05;
                                                    if (c34558GbV != null) {
                                                    }
                                                }
                                            } else {
                                                AbstractC22357AkI.A0S(c30604EVu.A0I).A03(communityMessagingLoggerModel);
                                                C30604EVu.A0I(c30604EVu, true);
                                                c34558GbV = c30604EVu.A05;
                                                if (c34558GbV != null) {
                                                    c34558GbV.A09();
                                                    C30604EVu.A09(c30604EVu);
                                                    if (C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_bulk_invite")) {
                                                        C34558GbV c34558GbV9 = c30604EVu.A05;
                                                        if (c34558GbV9 != null) {
                                                            Integer num4 = c34558GbV9.A0W;
                                                            num = C0RG.A0C;
                                                            if (num4 != num && c34558GbV9.A08().isEmpty()) {
                                                                C34558GbV c34558GbV10 = c30604EVu.A05;
                                                                String str10 = "viewDataModel";
                                                                if (c34558GbV10 != null) {
                                                                    int i6 = c34558GbV10.A01;
                                                                    if (i6 == AbstractC33026Fie.A00(num3) || i6 == AbstractC33026Fie.A00(num)) {
                                                                        ThreadKey threadKey3 = c34558GbV10.A0O;
                                                                        if (threadKey3 == null) {
                                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                                        }
                                                                        long j3 = threadKey3.A04;
                                                                        ArrayList arrayListA08 = c34558GbV10.A08();
                                                                        C34558GbV c34558GbV11 = c30604EVu.A05;
                                                                        if (c34558GbV11 != null) {
                                                                            C30604EVu.A0G(c30604EVu, c34558GbV11.A0f, arrayListA08, j3);
                                                                            GCU gcu2 = c30604EVu.A06;
                                                                            if (gcu2 == null) {
                                                                                str10 = "channelInviteMsysApiHelper";
                                                                            } else {
                                                                                FbUserSession fbUserSession5 = c30604EVu.A00;
                                                                                if (fbUserSession5 != null) {
                                                                                    C34558GbV c34558GbV12 = c30604EVu.A05;
                                                                                    if (c34558GbV12 != null) {
                                                                                        ThreadKey threadKey4 = c34558GbV12.A0O;
                                                                                        if (threadKey4 == null) {
                                                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                                                        }
                                                                                        long j4 = threadKey4.A04;
                                                                                        CLR clrA053 = c34558GbV12.A05();
                                                                                        C34558GbV c34558GbV13 = c30604EVu.A05;
                                                                                        if (c34558GbV13 != null) {
                                                                                            int i7 = c34558GbV13.A00;
                                                                                            ArrayList arrayListA082 = c34558GbV13.A08();
                                                                                            C34558GbV c34558GbV14 = c30604EVu.A05;
                                                                                            if (c34558GbV14 != null) {
                                                                                                Long l = c34558GbV14.A0X;
                                                                                                MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                                                                                                C52742Wq c52742Wq = (C52742Wq) C1C7.A05(fbUserSession5, 65699);
                                                                                                int iOrdinal = clrA053.ordinal();
                                                                                                String strA002 = iOrdinal != 10 ? iOrdinal != 2 ? "" : "messenger_community_messaging:channel_header_invite_button" : AbstractC50862Ofx.A00(1);
                                                                                                PrivacyContext privacyContextA00 = AbstractC22357AkI.A0f(gcu2.A01).A00("353464328990974");
                                                                                                EDK edkA01 = EDK.A01(mutableLiveDataA0A, gcu2, 10);
                                                                                                interfaceExecutorC879147rARm = c52742Wq.mMailboxApiHandleMetaProvider.ARm(0);
                                                                                                mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, edkA01);
                                                                                                c59062Thb = new C59062Thb(c52742Wq, mailboxFutureImplA06, privacyContextA00, l, strA002, arrayListA082, i7, j4);
                                                                                                if (!interfaceExecutorC879147rARm.CtE(c59062Thb)) {
                                                                                                    mailboxFutureImplA06.cancel(false);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        G9M g9m3 = c30604EVu.A07;
                                                                        if (g9m3 == null) {
                                                                            str10 = "communityInviteMsysApiHelper";
                                                                        } else {
                                                                            FbUserSession fbUserSession6 = c30604EVu.A00;
                                                                            if (fbUserSession6 != null) {
                                                                                ThreadKey threadKey5 = c34558GbV10.A0O;
                                                                                if (threadKey5 == null) {
                                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                                }
                                                                                long j5 = threadKey5.A04;
                                                                                int i8 = c34558GbV10.A00;
                                                                                ArrayList arrayListA083 = c34558GbV10.A08();
                                                                                C34558GbV c34558GbV15 = c30604EVu.A05;
                                                                                if (c34558GbV15 != null) {
                                                                                    Long l2 = c34558GbV15.A0X;
                                                                                    C52742Wq c52742Wq2 = (C52742Wq) C1C7.A05(fbUserSession6, 65699);
                                                                                    PrivacyContext privacyContextA002 = AbstractC22357AkI.A0f(g9m3.A00).A00("353464328990974");
                                                                                    interfaceExecutorC879147rARm = c52742Wq2.mMailboxApiHandleMetaProvider.ARm(0);
                                                                                    mailboxFutureImplA06 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                                                                                    c59062Thb = new GxM(c52742Wq2, mailboxFutureImplA06, privacyContextA002, l2, arrayListA083, i8, j5);
                                                                                    if (!interfaceExecutorC879147rARm.CtE(c59062Thb)) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if (C30604EVu.A0L(new C35035GjS(c30604EVu, 0), c30604EVu)) {
                                                                    }
                                                                }
                                                                C24750yX.A0O(str10);
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            C34558GbV c34558GbV16 = c30604EVu.A05;
                                                            if (c34558GbV16 != null) {
                                                                int i9 = c34558GbV16.A01;
                                                                if (i9 == iA00 || i9 == AbstractC33026Fie.A00(num)) {
                                                                    gcu = c30604EVu.A06;
                                                                    if (gcu != null) {
                                                                        fbUserSession3 = c30604EVu.A00;
                                                                        if (fbUserSession3 != null) {
                                                                            ThreadKey threadKey6 = c34558GbV16.A0O;
                                                                            if (threadKey6 == null) {
                                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                                            }
                                                                            j2 = threadKey6.A04;
                                                                            clrA052 = c34558GbV16.A05();
                                                                            C34558GbV c34558GbV17 = c30604EVu.A05;
                                                                            if (c34558GbV17 != null) {
                                                                                i2 = c34558GbV17.A00;
                                                                                gcu.A01(fbUserSession3, clrA052, Integer.valueOf(i2), arrayListA1S, j2);
                                                                                if (C30604EVu.A0L(new C35035GjS(c30604EVu, 0), c30604EVu) || C30604EVu.A0O(c30604EVu)) {
                                                                                    return;
                                                                                }
                                                                                C30604EVu.A0H(c30604EVu, c30604EVu.mTag, false);
                                                                                if (!C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_invite")) {
                                                                                    c30604EVu.mFragmentManager.A0v();
                                                                                    if (C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_see_more_bulk_invite")) {
                                                                                        C0X0 c0x0 = c30604EVu.mFragmentManager;
                                                                                        if (c0x0.A0T() > 0) {
                                                                                            c0x0.A0v();
                                                                                        }
                                                                                    }
                                                                                }
                                                                                view = c30604EVu.mView;
                                                                                if (view == null) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    C24750yX.A0O("channelInviteMsysApiHelper");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                g9m2 = c30604EVu.A07;
                                                                if (g9m2 != null) {
                                                                    context = c30604EVu.getContext();
                                                                    if (context == null) {
                                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                                    }
                                                                    fbUserSession2 = c30604EVu.A00;
                                                                    if (fbUserSession2 != null) {
                                                                        C34558GbV c34558GbV18 = c30604EVu.A05;
                                                                        if (c34558GbV18 != null) {
                                                                            ThreadKey threadKey7 = c34558GbV18.A0O;
                                                                            if (threadKey7 == null) {
                                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                                            }
                                                                            j = threadKey7.A04;
                                                                            listA17 = ECG.A17(c34558GbV18.A0m);
                                                                            c34558GbV2 = c30604EVu.A05;
                                                                            if (c34558GbV2 != null) {
                                                                                Map map2 = c34558GbV2.A0k;
                                                                                listA0m = AbstractC12100Xa.A0m(c34558GbV2.A0l.keySet());
                                                                                strA04 = C30604EVu.A04(c30604EVu);
                                                                                C34558GbV c34558GbV19 = c30604EVu.A05;
                                                                                if (c34558GbV19 != null) {
                                                                                    String str11 = c34558GbV19.A0e;
                                                                                    C35454GsY c35454GsY2 = c34558GbV19.A0Q;
                                                                                    clrA05 = c34558GbV19.A05();
                                                                                    g9m = g9m2;
                                                                                    fbUserSession = fbUserSession2;
                                                                                    c35454GsY = c35454GsY2;
                                                                                    str = str11;
                                                                                    arrayList = arrayListA1S;
                                                                                    map = map2;
                                                                                    g9m.A00(context, fbUserSession, clrA05, c35454GsY, strA04, str, arrayList, listA17, listA0m, map, j);
                                                                                    if (C30604EVu.A0L(new C35035GjS(c30604EVu, 0), c30604EVu)) {
                                                                                        return;
                                                                                    } else {
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                                C24750yX.A0O("communityInviteMsysApiHelper");
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            C24750yX.A0O("fbUserSession");
                                                            throw C0RU.createAndThrow();
                                                        }
                                                    } else {
                                                        if (C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_fb_preset_invite_flow") || C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_see_more_bulk_invite")) {
                                                            C34558GbV c34558GbV20 = c30604EVu.A05;
                                                            if (c34558GbV20 != null) {
                                                                int i10 = c34558GbV20.A01;
                                                                if (i10 != iA00) {
                                                                    num = C0RG.A0C;
                                                                    if (i10 != AbstractC33026Fie.A00(num)) {
                                                                        Integer num5 = c34558GbV20.A0W;
                                                                        if (num5 == num3 || num5 == num) {
                                                                            G9M g9m4 = c30604EVu.A07;
                                                                            if (g9m4 != null) {
                                                                                context = c30604EVu.getContext();
                                                                                if (context == null) {
                                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                                }
                                                                                FbUserSession fbUserSession7 = c30604EVu.A00;
                                                                                if (fbUserSession7 != null) {
                                                                                    C34558GbV c34558GbV21 = c30604EVu.A05;
                                                                                    if (c34558GbV21 != null) {
                                                                                        ThreadKey threadKey8 = c34558GbV21.A0O;
                                                                                        if (threadKey8 == null) {
                                                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                                                        }
                                                                                        j = threadKey8.A04;
                                                                                        listA17 = ECG.A17(c34558GbV21.A0m);
                                                                                        C34558GbV c34558GbV22 = c30604EVu.A05;
                                                                                        if (c34558GbV22 != null) {
                                                                                            Map map3 = c34558GbV22.A0k;
                                                                                            listA0m = AbstractC12100Xa.A0m(c34558GbV22.A0l.keySet());
                                                                                            strA04 = C30604EVu.A04(c30604EVu);
                                                                                            C34558GbV c34558GbV23 = c30604EVu.A05;
                                                                                            if (c34558GbV23 != null) {
                                                                                                String str12 = c34558GbV23.A0e;
                                                                                                C35454GsY c35454GsY3 = c34558GbV23.A0Q;
                                                                                                clrA05 = c34558GbV23.A05();
                                                                                                g9m = g9m4;
                                                                                                fbUserSession = fbUserSession7;
                                                                                                c35454GsY = c35454GsY3;
                                                                                                str = str12;
                                                                                                arrayList = arrayListA1S;
                                                                                                map = map3;
                                                                                                g9m.A00(context, fbUserSession, clrA05, c35454GsY, strA04, str, arrayList, listA17, listA0m, map, j);
                                                                                                if (C30604EVu.A0L(new C35035GjS(c30604EVu, 0), c30604EVu)) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            C24750yX.A0O("communityInviteMsysApiHelper");
                                                                            throw C0RU.createAndThrow();
                                                                        }
                                                                        C24750yX.A0O("fbUserSession");
                                                                        throw C0RU.createAndThrow();
                                                                    }
                                                                    int i11 = i10 != iA00 ? CommunityMemberListSource.A08.value : CommunityMemberListSource.A09.value;
                                                                    threadKey = c34558GbV20.A0O;
                                                                    if (threadKey != null) {
                                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                                    }
                                                                    C30604EVu.A0G(c30604EVu, null, arrayListA1S, threadKey.A04);
                                                                    GCU gcu3 = c30604EVu.A06;
                                                                    if (gcu3 != null) {
                                                                        FbUserSession fbUserSession8 = c30604EVu.A00;
                                                                        if (fbUserSession8 != null) {
                                                                            C34558GbV c34558GbV24 = c30604EVu.A05;
                                                                            if (c34558GbV24 != null) {
                                                                                ThreadKey threadKey9 = c34558GbV24.A0O;
                                                                                if (threadKey9 == null) {
                                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                                }
                                                                                gcu3.A01(fbUserSession8, c34558GbV24.A05(), Integer.valueOf(i11), arrayListA1S, threadKey9.A04);
                                                                                if (C30604EVu.A0L(new C35035GjS(c30604EVu, 0), c30604EVu)) {
                                                                                }
                                                                            }
                                                                        }
                                                                        C24750yX.A0O("fbUserSession");
                                                                        throw C0RU.createAndThrow();
                                                                    }
                                                                    C24750yX.A0O("channelInviteMsysApiHelper");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                if (i10 != iA00) {
                                                                }
                                                                threadKey = c34558GbV20.A0O;
                                                                if (threadKey != null) {
                                                                }
                                                            }
                                                        } else {
                                                            C34558GbV c34558GbV25 = c30604EVu.A05;
                                                            if (c34558GbV25 != null) {
                                                                int i12 = c34558GbV25.A01;
                                                                if (i12 == AbstractC33026Fie.A00(C0RG.A0C)) {
                                                                    ThreadKey threadKey10 = c34558GbV25.A0O;
                                                                    if (threadKey10 == null) {
                                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                                    }
                                                                    C30604EVu.A0G(c30604EVu, null, arrayListA1S, threadKey10.A04);
                                                                    gcu = c30604EVu.A06;
                                                                    if (gcu != null) {
                                                                        fbUserSession3 = c30604EVu.A00;
                                                                        if (fbUserSession3 != null) {
                                                                            C34558GbV c34558GbV26 = c30604EVu.A05;
                                                                            if (c34558GbV26 != null) {
                                                                                ThreadKey threadKey11 = c34558GbV26.A0O;
                                                                                if (threadKey11 == null) {
                                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                                }
                                                                                j2 = threadKey11.A04;
                                                                                clrA052 = c34558GbV26.A05();
                                                                                i2 = CommunityMemberListSource.A09.value;
                                                                                gcu.A01(fbUserSession3, clrA052, Integer.valueOf(i2), arrayListA1S, j2);
                                                                                if (C30604EVu.A0L(new C35035GjS(c30604EVu, 0), c30604EVu)) {
                                                                                }
                                                                            }
                                                                        }
                                                                        C24750yX.A0O("fbUserSession");
                                                                        throw C0RU.createAndThrow();
                                                                    }
                                                                    C24750yX.A0O("channelInviteMsysApiHelper");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                if (i12 != iA00) {
                                                                    g9m2 = c30604EVu.A07;
                                                                    if (g9m2 != null) {
                                                                        context = c30604EVu.getContext();
                                                                        if (context == null) {
                                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                                        }
                                                                        fbUserSession2 = c30604EVu.A00;
                                                                        if (fbUserSession2 != null) {
                                                                            C34558GbV c34558GbV27 = c30604EVu.A05;
                                                                            if (c34558GbV27 != null) {
                                                                                ThreadKey threadKey12 = c34558GbV27.A0O;
                                                                                if (threadKey12 == null) {
                                                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                                                }
                                                                                j = threadKey12.A04;
                                                                                listA17 = ECG.A17(c34558GbV27.A0m);
                                                                                c34558GbV2 = c30604EVu.A05;
                                                                                if (c34558GbV2 != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                        C24750yX.A0O("fbUserSession");
                                                                        throw C0RU.createAndThrow();
                                                                    }
                                                                    C24750yX.A0O("communityInviteMsysApiHelper");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                GCU gcu4 = c30604EVu.A06;
                                                                if (gcu4 != null) {
                                                                    Context context2 = c30604EVu.getContext();
                                                                    if (context2 == null) {
                                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                                    }
                                                                    FbUserSession fbUserSession9 = c30604EVu.A00;
                                                                    if (fbUserSession9 != null) {
                                                                        C34558GbV c34558GbV28 = c30604EVu.A05;
                                                                        if (c34558GbV28 != null) {
                                                                            List listA172 = ECG.A17(c34558GbV28.A0m);
                                                                            C34558GbV c34558GbV29 = c30604EVu.A05;
                                                                            if (c34558GbV29 != null) {
                                                                                Map map4 = c34558GbV29.A0k;
                                                                                List listA0m3 = AbstractC12100Xa.A0m(c34558GbV29.A0l.keySet());
                                                                                String strA042 = C30604EVu.A04(c30604EVu);
                                                                                C34558GbV c34558GbV30 = c30604EVu.A05;
                                                                                if (c34558GbV30 != null) {
                                                                                    String str13 = c34558GbV30.A0e;
                                                                                    C35454GsY c35454GsY4 = c34558GbV30.A0Q;
                                                                                    ThreadKey threadKey13 = c34558GbV30.A0O;
                                                                                    if (threadKey13 == null) {
                                                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                                                    }
                                                                                    long j6 = threadKey13.A04;
                                                                                    CLR clrA054 = c34558GbV30.A05();
                                                                                    C34558GbV c34558GbV31 = c30604EVu.A05;
                                                                                    if (c34558GbV31 != null) {
                                                                                        Integer numValueOf = Integer.valueOf(c34558GbV31.A00);
                                                                                        Boolean boolValueOf = Boolean.valueOf(c34558GbV31.A0D());
                                                                                        C34558GbV c34558GbV32 = c30604EVu.A05;
                                                                                        if (c34558GbV32 != null) {
                                                                                            long j7 = c34558GbV32.A02;
                                                                                            C24750yX.A0G(map4, 4);
                                                                                            if (strA042 == null || str13 == null || c35454GsY4 == null || !C18O.A1Y(boolValueOf, false)) {
                                                                                                gcu4.A01(fbUserSession9, clrA054, numValueOf, arrayListA1S, j6);
                                                                                            } else {
                                                                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                                                                                int iA002 = C1Vd.A00(AbstractC33505Fqk.A00, C273418w.A09(gcu4.A02), -1);
                                                                                                if (iA002 <= 0 || listA172.size() + listA0m3.size() <= iA002) {
                                                                                                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                                                                                                    for (Object obj : listA172) {
                                                                                                        if (!map4.containsKey(((User) obj).A17)) {
                                                                                                            arrayListA0t3.add(obj);
                                                                                                        }
                                                                                                    }
                                                                                                    arrayListA0t.addAll(arrayListA0t3);
                                                                                                    listSubList = listA0m3;
                                                                                                } else if (listA0m3.size() > iA002) {
                                                                                                    listSubList = listA0m3.subList(0, iA002);
                                                                                                } else {
                                                                                                    arrayListA0t2.addAll(listA0m3);
                                                                                                    int size = iA002 - listA0m3.size();
                                                                                                    Iterator it3 = listA172.iterator();
                                                                                                    while (it3.hasNext()) {
                                                                                                        User userA0Z = C18N.A0Z(it3);
                                                                                                        if (size > 0 && !map4.containsKey(userA0Z.A17)) {
                                                                                                            arrayListA0t.add(userA0Z);
                                                                                                            size--;
                                                                                                        }
                                                                                                    }
                                                                                                    C34366GKc c34366GKc = (C34366GKc) AbstractC272018e.A05(82549);
                                                                                                    c34366GKc.A02(context2, fbUserSession9, c35454GsY4, strA042, str13, arrayListA0t, j7, true);
                                                                                                    c34366GKc.A01(context2, fbUserSession9, null, c35454GsY4, strA042, str13, arrayListA0t2, j7, true, false, false);
                                                                                                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA0m3);
                                                                                                    it = listA0m3.iterator();
                                                                                                    while (it.hasNext()) {
                                                                                                        C18N.A1R(arrayListA1S2, ECF.A0m(it).A0w());
                                                                                                    }
                                                                                                    MailboxFeature mailboxFeature = (MailboxFeature) C1C7.A02(null, fbUserSession9, 65699);
                                                                                                    int iOrdinal2 = clrA054.ordinal();
                                                                                                    String strA003 = iOrdinal2 == 10 ? iOrdinal2 != 2 ? "" : "messenger_community_messaging:channel_header_invite_button" : AbstractC50862Ofx.A00(1);
                                                                                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
                                                                                                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                                                                                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new GxU(mailboxFutureImplA04, arrayListA1S2, mailboxFeature, arrayListA1S, strA003, 1, j6), false);
                                                                                                }
                                                                                                arrayListA0t2.addAll(listSubList);
                                                                                                C34366GKc c34366GKc2 = (C34366GKc) AbstractC272018e.A05(82549);
                                                                                                c34366GKc2.A02(context2, fbUserSession9, c35454GsY4, strA042, str13, arrayListA0t, j7, true);
                                                                                                c34366GKc2.A01(context2, fbUserSession9, null, c35454GsY4, strA042, str13, arrayListA0t2, j7, true, false, false);
                                                                                                ArrayList arrayListA1S22 = AnonymousClass177.A1S(listA0m3);
                                                                                                it = listA0m3.iterator();
                                                                                                while (it.hasNext()) {
                                                                                                }
                                                                                                MailboxFeature mailboxFeature2 = (MailboxFeature) C1C7.A02(null, fbUserSession9, 65699);
                                                                                                int iOrdinal22 = clrA054.ordinal();
                                                                                                if (iOrdinal22 == 10) {
                                                                                                }
                                                                                                InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(mailboxFeature2, 0);
                                                                                                MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                                                                                                C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new GxU(mailboxFutureImplA042, arrayListA1S22, mailboxFeature2, arrayListA1S, strA003, 1, j6), false);
                                                                                            }
                                                                                            if (C30604EVu.A0L(new C35035GjS(c30604EVu, 0), c30604EVu)) {
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    C24750yX.A0O("fbUserSession");
                                                                    throw C0RU.createAndThrow();
                                                                }
                                                                C24750yX.A0O("channelInviteMsysApiHelper");
                                                                throw C0RU.createAndThrow();
                                                            }
                                                        }
                                                        view = c30604EVu.mView;
                                                        if (view == null) {
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        view = c30604EVu.mView;
                        if (view == null) {
                            return;
                        }
                        C93834aM c93834aM = (C93834aM) C273418w.A0D(c30604EVu.A0N);
                        MigColorScheme migColorScheme = c30604EVu.A0A;
                        if (migColorScheme == null) {
                            str4 = "colorScheme";
                        } else {
                            Resources resourcesA05 = AbstractC93744aC.A05(c30604EVu);
                            C34558GbV c34558GbV33 = c30604EVu.A05;
                            if (c34558GbV33 != null) {
                                if (c34558GbV33.A0m.size() != 1) {
                                    i = 2132021669;
                                } else {
                                    C34558GbV c34558GbV34 = c30604EVu.A05;
                                    if (c34558GbV34 != null) {
                                        boolean zIsEmpty = c34558GbV34.A0l.isEmpty();
                                        i = 2132021666;
                                        if (!zIsEmpty) {
                                        }
                                    }
                                }
                                c93834aM.A04(view, migColorScheme, AbstractC93744aC.A0k(resourcesA05, i));
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O(str4);
                throw C0RU.createAndThrow();
            case 1:
                C30600EVo c30600EVo = (C30600EVo) this.A00;
                AbstractC42681u7.A02(null, null, new C22448Alo(c30600EVo.A1X(), null, 6), LifecycleOwnerKt.getLifecycleScope(c30600EVo.getViewLifecycleOwner()), 3);
                return;
            case 2:
                F2j f2j = (F2j) this.A00;
                GRi gRi = f2j.A06;
                if (gRi.A0Z.isEmpty()) {
                    g9o = (G9O) f2j.A0G.get();
                    str2 = "pickedUsers is empty";
                } else if (gRi.A0e) {
                    g9o = (G9O) f2j.A0G.get();
                    str2 = "isFinishing is true";
                } else {
                    f2j.A07.A03(false);
                    F2j.A0C(f2j, f2j.A05.A00);
                    GA5 ga5A02 = F2j.A02(f2j);
                    if (ga5A02 != null) {
                        GRi gRi2 = f2j.A06;
                        ThreadKey threadKey14 = gRi2.A0O;
                        ArrayList arrayList2 = gRi2.A0Z;
                        C18O.A1K(threadKey14, 0, arrayList2);
                        if (threadKey14.A1L()) {
                            CNO cno = CNO.SINGLE_CLICK;
                            FO4 fo4 = FO4.OMNIPICKER;
                            String strA0g = C18O.A0g(threadKey14);
                            EnumC32523FNz enumC32523FNz = EnumC32523FNz.ADD_USERS_CONFIRM;
                            ArrayList arrayListA1S3 = AnonymousClass177.A1S(arrayList2);
                            Iterator it4 = arrayList2.iterator();
                            while (it4.hasNext()) {
                                arrayListA1S3.add(AbstractC22357AkI.A0i(C18N.A0Z(it4)));
                            }
                            List listA0j = AbstractC12100Xa.A0j(arrayListA1S3);
                            C08540Fu c08540FuA0E = C05A.A0E();
                            C24750yX.A0G(c08540FuA0E, 10);
                            C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(ga5A02.A01), "messenger_group_chat_click_event"), 97);
                            if (C0JZ.A00(c56332fOA0I)) {
                                c56332fOA0I.A08(cno, "event_type");
                                EST est = new EST();
                                est.A01(fo4, "surface");
                                est.A01(null, "section");
                                est.A01(null, "entry_point");
                                c56332fOA0I.A09(est, "surface");
                                EUA.A00(enumC32523FNz, c56332fOA0I, strA0g, listA0j);
                                c56332fOA0I.A0C("error_code_description", null);
                                c56332fOA0I.A0F(c08540FuA0E);
                                c56332fOA0I.Beo();
                            }
                        }
                    }
                    ThreadSummary threadSummaryA00 = GRi.A00(f2j.A06);
                    if ((threadSummaryA00 == null || !threadSummaryA00.A2c) && C2BO.A02(f2j.A06.A0Z)) {
                        GRi gRi3 = f2j.A06;
                        if (!gRi3.A0e) {
                            gRi3.A0e = true;
                            ThreadKey threadKey15 = gRi3.A0N;
                            C0M4 c0m4 = f2j.A0I;
                            C1E6.A0C(c0m4, ED8.A00(threadKey15, f2j, 52), EDO.A00((AnonymousClass469) c0m4.get(), f2j, threadKey15, 8));
                        }
                        g9o = (G9O) f2j.A0G.get();
                        str2 = "it's not xac thread and has interop recipient";
                    } else {
                        Context contextRequireContext = f2j.requireContext();
                        ThreadSummary threadSummaryA002 = GRi.A00(f2j.A06);
                        boolean z = true;
                        if (!f2j.A08.A0U) {
                            GI9 gi9 = (GI9) f2j.A0L.get();
                            FbUserSession fbUserSession10 = f2j.A00;
                            Preconditions.checkNotNull(fbUserSession10);
                            GTI gti = new GTI(f2j, 6);
                            C24750yX.A0G(fbUserSession10, 0);
                            if (((G9S) C273418w.A0D(gi9.A01)).A00(threadSummaryA002)) {
                                GI9.A00(contextRequireContext, gti, gi9);
                            } else if (!((G9S) f2j.A0J.get()).A00(threadSummaryA002)) {
                                G2A g2a = (G2A) AbstractC272018e.A05(98709);
                                FbUserSession fbUserSession11 = f2j.A00;
                                Preconditions.checkNotNull(fbUserSession11);
                                Context context3 = f2j.getContext();
                                ThreadSummary threadSummaryA003 = GRi.A00(f2j.A06);
                                Preconditions.checkNotNull(threadSummaryA003);
                                GUS gusA00 = GUS.A00(f2j, 68);
                                C24750yX.A0G(fbUserSession11, 0);
                                C24750yX.A0H(context3, 1, threadSummaryA003);
                                C113355Tl c113355Tl = (C113355Tl) C273418w.A0D(g2a.A02);
                                if (c113355Tl.A06(threadSummaryA003) && c113355Tl.A05(threadSummaryA003) && !c113355Tl.A09(threadSummaryA003)) {
                                    C0M4 c0m42 = g2a.A01.A00;
                                    FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
                                    C28051Cd c28051Cd = C1DM.A08;
                                    ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummaryA003);
                                    if (!fbSharedPreferencesA0R.Ac7(C5S3.A01(threadKeyA0b), false)) {
                                        C18N.A1I(C18P.A0U(c0m42), C5S3.A01(threadKeyA0b), true);
                                        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context3);
                                        C273418w.A0G(g2a.A00);
                                        C24750yX.A0I(context3, migColorSchemeA0Y);
                                        c23061AwOA04 = new C23061AwO(context3, migColorSchemeA0Y);
                                        c23061AwOA04.A0M(2132018056);
                                        c23061AwOA04.A05(2132018055);
                                        c23061AwOA04.A0B(null, 2132019731);
                                        c23061AwOA04.A0D(gusA00, 2132029487);
                                    }
                                    AbstractC22355AkG.A17(c23061AwOA04);
                                } else {
                                    C32795Fc2 c32795Fc2 = (C32795Fc2) f2j.A0F.get();
                                    Preconditions.checkNotNull(f2j.A00);
                                    Context context4 = f2j.getContext();
                                    ThreadKey threadKey16 = f2j.A08.A00;
                                    GUS gusA002 = GUS.A00(f2j, 69);
                                    GUS gusA003 = GUS.A00(f2j, 70);
                                    if (ThreadKey.A0V(threadKey16) || C18N.A0Q(c32795Fc2.A02).Ac7(C1DM.A1i, false)) {
                                        z = false;
                                    } else {
                                        c23061AwOA04 = ((C93784aG) AbstractC272018e.A09(c32795Fc2.A06, 68401)).A04(context4);
                                        c23061AwOA04.A0M(2132027069);
                                        c23061AwOA04.A05(2132027068);
                                        c23061AwOA04.A0K(true);
                                        c23061AwOA04.A0D(gusA002, 2132027067);
                                        c23061AwOA04.A08(gusA003);
                                        AbstractC22355AkG.A17(c23061AwOA04);
                                    }
                                }
                            }
                            g9o = (G9O) f2j.A0G.get();
                            if (!z) {
                                g9o.A00(F2j.__redex_internal_original_name, "addGroupMember");
                                F2j.A04(f2j);
                                return;
                            }
                            str2 = "showing dialog";
                        }
                    }
                }
                g9o.A00(F2j.__redex_internal_original_name, str2);
                return;
            case 3:
                F2m f2m = (F2m) this.A00;
                if (f2m.A0d) {
                    return;
                }
                f2m.A0I.A03(false);
                F2m.A0P(f2m, f2m.A0F.A00);
                if (F2m.A0Y(f2m)) {
                    if (f2m.A0L.A0a) {
                        if (((EVP) f2m).A00 != null) {
                            Object objA04 = C1C7.A04(f2m.A06, 82331);
                            Object objClone = f2m.A1A.clone();
                            C24750yX.A0G(objClone, 0);
                            AbstractC42681u7.A02(null, null, new C29046Dm8(objClone, objA04, null, 28), AbstractC93754aD.A10(), 3);
                            ((EVP) f2m).A00.CGm();
                            return;
                        }
                        return;
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    ArrayList arrayList3 = f2m.A1A;
                    builder.addAll(arrayList3);
                    ImmutableList immutableListA14 = ECF.A14(builder, f2m.A0t.get());
                    if (F2m.A0Z(f2m)) {
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList3);
                        InterfaceC875145m interfaceC875145m = f2m.A07;
                        String str14 = f2m.A0R;
                        EnumC25946CKs enumC25946CKs = f2m.A0N;
                        int i13 = F2m.A0b(f2m, immutableListCopyOf) ? f2m.A01 : 100;
                        int iA02 = f2m.A0L.A02();
                        C24750yX.A0G(immutableListCopyOf, 2);
                        String strA004 = AbstractC22351AkC.A00(372);
                        if (interfaceC875145m != null) {
                            try {
                                if (interfaceC875145m.Baj()) {
                                    Bundle bundleA0G = C18N.A0G();
                                    bundleA0G.putString(AbstractC22351AkC.A00(564), str14);
                                    bundleA0G.putInt(AbstractC22351AkC.A00(689), i13);
                                    bundleA0G.putInt(AbstractC22351AkC.A00(688), iA02);
                                    bundleA0G.putParcelableArray(AbstractC22351AkC.A00(565), (Parcelable[]) immutableListCopyOf.toArray(new User[0]));
                                    if (enumC25946CKs == null) {
                                        enumC25946CKs = B54.A0D;
                                    }
                                    bundleA0G.putString(AbstractC22351AkC.A00(561), enumC25946CKs.strVal);
                                    B54 b54 = new B54();
                                    b54.setArguments(bundleA0G);
                                    interfaceC875145m.CqG(b54, strA004);
                                    return;
                                }
                            } catch (IllegalStateException e) {
                                C18960nH.A0H(strA004, "failed to show fragment: ", e);
                            }
                        }
                    }
                    ((C78643l3) f2m.A08.get()).A06(AbstractC33234FmA.A00(f2m.A0K), f2m.A0b ? FO5.NAVIGATION_BAR : FO5.OMNIPICKER_SHEET, FNk.COMPLETE_GROUP_CREATION, null, immutableListA14, f2m.A0R);
                    F2m.A0M(f2m, immutableListA14);
                    return;
                }
                return;
            default:
                B4Y b4y = (B4Y) this.A00;
                int i14 = B4Y.A0O;
                C179708cY c179708cY = (C179708cY) C273418w.A0D(b4y.A0J);
                boolean z2 = b4y.A08;
                C179708cY.A00(c179708cY).markerStart(946999519, true);
                C179708cY.A00(c179708cY).markerAnnotate(946999519, C18M.A00(75), z2 ? "broadcast" : "social");
                String str15 = b4y.A07;
                if (str15 == null) {
                    str3 = "threadName";
                } else {
                    String strA0r = AbstractC93744aC.A0r(str15);
                    String str16 = b4y.A06;
                    ImmutableList immutableList2 = b4y.A05;
                    if (immutableList2 == null) {
                        str3 = "selectedGradientColors";
                    } else if (str16 == null || !(!AbstractC18130li.A0Q(str16))) {
                        boolean z3 = C27816D5r.A01(immutableList2) ? false : true;
                        boolean z4 = !z3;
                        if (b4y.A08) {
                            C273418w.A0G(b4y.A0H);
                            CJW cjw = b4y.A03;
                            if (cjw != null) {
                                C24750yX.A0G(strA0r, 0);
                                C22369AkV.A05(CO7.A0Q, null, C05A.A03(C18N.A17("thread_name", strA0r), AbstractC22357AkI.A14("has_thread_photo", z4), C18N.A17("entry_point", C118315hS.A05(cjw))), 83, 8, C118315hS.A00(cjw));
                            }
                            str3 = "entryPoint";
                        } else {
                            C273418w.A0G(b4y.A0I);
                            FbUserSession fbUserSession12 = b4y.A00;
                            if (fbUserSession12 != null) {
                                boolean z5 = b4y.A0A;
                                C24750yX.A0G(strA0r, 1);
                                C30185ECc.A0C(fbUserSession12, null, C05A.A0D(C18N.A17("thread_name", strA0r), AbstractC22357AkI.A14("has_thread_photo", z4), AbstractC22357AkI.A14("request_approval_to_join", z5)), 58, 10, 2);
                            }
                            str3 = "fbUserSession";
                        }
                        if (b4y.A08 && b4y.A0D) {
                            C273418w.A0G(b4y.A0H);
                            if (b4y.A00 != null) {
                                CJW cjw2 = b4y.A03;
                                if (cjw2 != null) {
                                    C22369AkV.A05(CO7.A09, null, C05A.A03(AbstractC22356AkH.A1b("featured_card_toggle_value", b4y.A0B ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT, C18N.A17("entry_point", C118315hS.A05(cjw2)))), 148, 89, C118315hS.A00(cjw2));
                                    immutableList = b4y.A05;
                                    if (immutableList == null) {
                                    }
                                }
                                str3 = "entryPoint";
                            }
                            str3 = "fbUserSession";
                        } else {
                            immutableList = b4y.A05;
                            if (immutableList == null) {
                                ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                                Iterator<E> it5 = immutableList.iterator();
                                while (it5.hasNext()) {
                                    arrayListA1R.add(AbstractC93754aD.A0t(AbstractC22363AkO.A0p(it5)));
                                }
                                ImmutableList immutableListM410of = ImmutableList.m410of();
                                ImmutableList.m410of();
                                boolean z6 = b4y.A08;
                                String str17 = b4y.A06;
                                ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) arrayListA1R);
                                C2N6.A07(immutableListCopyOf2, "selectedGradientColors");
                                boolean z7 = b4y.A0A;
                                boolean z8 = b4y.A0B;
                                boolean z9 = b4y.A0C;
                                CJW cjw3 = b4y.A03;
                                if (cjw3 != null) {
                                    int iOrdinal3 = cjw3.ordinal();
                                    if (iOrdinal3 == 1) {
                                        i3 = 109;
                                    } else if (iOrdinal3 != 2) {
                                        strA00 = XplatRemoteAsset.UNKNOWN;
                                        CreatePublicChatParams createPublicChatParams = new CreatePublicChatParams();
                                        createPublicChatParams.A02 = strA00;
                                        createPublicChatParams.A06 = z7;
                                        createPublicChatParams.A07 = z6;
                                        createPublicChatParams.A08 = z8;
                                        createPublicChatParams.A09 = z9;
                                        createPublicChatParams.A03 = null;
                                        C2N6.A07(immutableListM410of, "recipients");
                                        createPublicChatParams.A00 = immutableListM410of;
                                        createPublicChatParams.A04 = str17;
                                        C2N6.A07(immutableListCopyOf2, "selectedGradientColors");
                                        createPublicChatParams.A01 = immutableListCopyOf2;
                                        createPublicChatParams.A05 = strA0r;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        fbUserSession4 = b4y.A00;
                                        str3 = "fbUserSession";
                                        if (fbUserSession4 != null) {
                                            FT4 ft4 = new FT4();
                                            ft4.A00 = fbUserSession4;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            Context contextRequireContext2 = b4y.requireContext();
                                            FbUserSession fbUserSession13 = b4y.A00;
                                            if (fbUserSession13 != null) {
                                                C26973Cmb c26973Cmb = b4y.A0M;
                                                LifecycleOwner viewLifecycleOwner = b4y.getViewLifecycleOwner();
                                                C24750yX.A0G(c26973Cmb, 3);
                                                C34629Gcf c34629Gcf = (C34629Gcf) C1C7.A02(null, fbUserSession13, 82530);
                                                GDQ gdq = (GDQ) AbstractC272018e.A07(contextRequireContext2, 82473);
                                                C03b c03bA01 = AnonymousClass016.A01(new C22590Ao9(contextRequireContext2, 39));
                                                C34820Gfu c34820GfuA03 = gdq.A03(contextRequireContext2, contextRequireContext2.getString(2132029062));
                                                MutableLiveData mutableLiveDataA0A2 = AbstractC22352AkD.A0A();
                                                Bundle bundleA0G2 = C18N.A0G();
                                                bundleA0G2.putParcelable(C18M.A00(696), createPublicChatParams);
                                                C1ER c1erA00 = C1EO.A00(bundleA0G2, c34629Gcf.A00, CallerContext.A0B(C34629Gcf.__redex_internal_original_name), AbstractC22359AkK.A0J(), C18M.A00(392), -1268521255);
                                                C24750yX.A0C(c1erA00);
                                                C273418w.A0J(c34629Gcf.A02, new C30635EYu(mutableLiveDataA0A2, c34629Gcf, 2), ECG.A09(c1erA00, true));
                                                C93814aK c93814aK = (C93814aK) c03bA01.getValue();
                                                C24750yX.A0C(c93814aK);
                                                c93814aK.A02();
                                                c34820GfuA03.ABM();
                                                ECG.A1C(viewLifecycleOwner, mutableLiveDataA0A2, new C22419AlJ(26, ft4, createPublicChatParams, c26973Cmb, c34820GfuA03, c03bA01), 22);
                                                return;
                                            }
                                        }
                                    } else {
                                        i3 = 110;
                                    }
                                    strA00 = AbstractC50862Ofx.A00(i3);
                                    CreatePublicChatParams createPublicChatParams2 = new CreatePublicChatParams();
                                    createPublicChatParams2.A02 = strA00;
                                    createPublicChatParams2.A06 = z7;
                                    createPublicChatParams2.A07 = z6;
                                    createPublicChatParams2.A08 = z8;
                                    createPublicChatParams2.A09 = z9;
                                    createPublicChatParams2.A03 = null;
                                    C2N6.A07(immutableListM410of, "recipients");
                                    createPublicChatParams2.A00 = immutableListM410of;
                                    createPublicChatParams2.A04 = str17;
                                    C2N6.A07(immutableListCopyOf2, "selectedGradientColors");
                                    createPublicChatParams2.A01 = immutableListCopyOf2;
                                    createPublicChatParams2.A05 = strA0r;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    fbUserSession4 = b4y.A00;
                                    str3 = "fbUserSession";
                                    if (fbUserSession4 != null) {
                                    }
                                } else {
                                    str3 = "entryPoint";
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC30118E9e
    public void CGo() {
        switch (this.f1893$t) {
            case 0:
                C30604EVu c30604EVu = (C30604EVu) this.A00;
                int i = C30604EVu.A0e;
                C34558GbV c34558GbV = c30604EVu.A05;
                if (c34558GbV != null) {
                    if (!c34558GbV.A0G()) {
                        C30604EVu.A07(GUS.A00(c30604EVu, 13), c30604EVu);
                        return;
                    }
                    if (C24750yX.areEqual(c30604EVu.mTag, "OmnipickerInviteToChannelFragment_invite")) {
                        C30604EVu.A0I(c30604EVu, false);
                        C34558GbV c34558GbV2 = c30604EVu.A05;
                        if (c34558GbV2 != null) {
                            c34558GbV2.A09();
                            if (!C30604EVu.A0L(new C35035GjS(c30604EVu, 1), c30604EVu) || C30604EVu.A0O(c30604EVu)) {
                                return;
                            }
                            C30604EVu.A0H(c30604EVu, c30604EVu.mTag, true);
                            return;
                        }
                    } else {
                        C30604EVu.A0A(c30604EVu);
                        C30604EVu.A09(c30604EVu);
                        C30604EVu.A0D(c30604EVu);
                        C34441GSb c34441GSb = (C34441GSb) C273418w.A0D(c30604EVu.A0J);
                        C34558GbV c34558GbV3 = c30604EVu.A05;
                        if (c34558GbV3 != null) {
                            c34441GSb.A07(c34558GbV3.A0V);
                            if (C30604EVu.A0L(new C35035GjS(c30604EVu, 1), c30604EVu)) {
                                return;
                            } else {
                                return;
                            }
                        }
                    }
                }
                C24750yX.A0O("viewDataModel");
                throw C0RU.createAndThrow();
            case 1:
                NetworkVerificationViewData networkVerificationViewDataA1X = ((C30600EVo) this.A00).A1X();
                AbstractC22357AkI.A0G(networkVerificationViewDataA1X.A04).A01(networkVerificationViewDataA1X.A02, EnumC25915CJn.A03);
                return;
            case 2:
            case 3:
            default:
                ((EVP) this.A00).Bqr();
                return;
            case 4:
                ((B4Y) this.A00).A1X();
                return;
        }
    }
}
