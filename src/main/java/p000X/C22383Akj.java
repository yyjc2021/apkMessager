package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.advancedcryptotransport.model.PeerDevice;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.inbox.fragment.plugins.core.eventsconfig.InboxEventsConfigProviderImpl;
import com.facebook.messaging.inbox.jewel.plugins.storyreaction.actionhandler.StoryReactionJewelActionHandler;
import com.facebook.messaging.integrity.frx.proactivewarning.model.ProactiveWarningInfo;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.memories.consent.MemoriesConsentActivity;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryPostSendViewerFragment;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Akj */
/* loaded from: classes6.dex */
public final class C22383Akj extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f864$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22383Akj(int i, Object obj, Object obj2) {
        super(1);
        this.f864$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    public static Object A00(Object obj) {
        C58462jc c58462jc;
        String strA0l;
        AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
        if (abstractC1519679d == null || (c58462jc = (C58462jc) abstractC1519679d.A03) == null) {
            return ImmutableList.m410of();
        }
        ImmutableList immutableListA1K = c58462jc.A1K(598363110, 1734969205);
        C24750yX.A0C(immutableListA1K);
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableListA1K);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
            C24750yX.A0F(ht4A0V);
            String strA0m = ht4A0V.A0m();
            String strA00 = null;
            if (strA0m != null && (strA0l = ht4A0V.A0l()) != null) {
                String strA0v = ht4A0V.A0v(GraphQLStringDefUtil.A00(), "GraphQLCelebrityResultProfileType", 1223909392);
                if (strA0v != null) {
                    int iHashCode = strA0v.hashCode();
                    if (iHashCode != -1549868451) {
                        if (iHashCode != 1954419285) {
                            if (iHashCode == 1954585489 && strA0v.equals("FACEBOOKUSER")) {
                                strA00 = "user";
                            }
                        } else if (strA0v.equals("FACEBOOKPAGE")) {
                            strA00 = "page";
                        }
                    } else if (strA0v.equals("INSTAGRAMUSER")) {
                        strA00 = C18M.A00(137);
                    }
                }
                C1CP c1cpA0g = AbstractC22352AkD.A0g();
                c1cpA0g.A04(strA0m);
                c1cpA0g.A0S = new Name(strA0l);
                String strA0i = ht4A0V.A0i();
                String str = strA0i;
                if (strA0i == null) {
                    str = "";
                }
                c1cpA0g.A1X = str;
                c1cpA0g.A1b = false;
                c1cpA0g.A1O = strA0i != null ? strA0i : "";
                c1cpA0g.A1d = false;
                c1cpA0g.A1W = strA00;
                c1cpA0g.A2M = C18O.A1W(ht4A0V.A0h(EnumC25982CMc.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -364184247), EnumC25982CMc.BLUE_VERIFIED);
                builder.add((Object) new User(c1cpA0g));
            }
        }
        return C1C4.A01(builder);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A01(Object obj, C22383Akj c22383Akj) {
        DXI dxi = (DXI) c22383Akj.A01;
        C147236tu c147236tuA00 = ((C147236tu) obj).A00(DXI.A0H(dxi));
        c147236tuA00.A02(dxi.A02);
        c147236tuA00.A04(dxi.A0V);
        ThreadKey threadKey = dxi.A0N;
        c147236tuA00.A03(threadKey);
        c147236tuA00.A0B = true;
        c147236tuA00.A0F = true;
        c147236tuA00.A0E = true;
        c147236tuA00.A01();
        boolean zA0a = dxi.A0a();
        Object objValueOf = Boolean.valueOf(zA0a);
        Object obj2 = objValueOf;
        if (objValueOf != null) {
            c147236tuA00.A0C = zA0a;
            boolean z = dxi.A10;
            Object objValueOf2 = Boolean.valueOf(z);
            obj2 = objValueOf2;
            if (objValueOf2 != null) {
                c147236tuA00.A0J = z;
                boolean zA13 = threadKey.A13();
                boolean z2 = false;
                if (!zA13) {
                    boolean z3 = C18N.A1X(dxi.A0V(), 36322589961899148L);
                    Boolean boolValueOf = Boolean.valueOf(z3);
                    obj2 = boolValueOf;
                    if (boolValueOf != null) {
                        c147236tuA00.A09 = boolValueOf.booleanValue();
                        if (zA13) {
                            dxi.A0Z();
                            if (C34781ei.A0F()) {
                                z2 = true;
                            }
                        }
                        Boolean boolValueOf2 = Boolean.valueOf(z2);
                        obj2 = boolValueOf2;
                        if (boolValueOf2 != null) {
                            c147236tuA00.A0A = boolValueOf2.booleanValue();
                            int iCsH = DXI.A0N(dxi).A03.CsH(C0RG.A0g);
                            Object objValueOf3 = Integer.valueOf(iCsH);
                            obj2 = objValueOf3;
                            if (objValueOf3 != null) {
                                c147236tuA00.A00 = iCsH;
                                Integer numValueOf = Integer.valueOf(threadKey.A19() ? 13 : 1);
                                obj2 = numValueOf;
                                if (numValueOf != null) {
                                    c147236tuA00.A01 = numValueOf.intValue();
                                    c147236tuA00.A04 = DXI.A0A(dxi);
                                    c147236tuA00.A0G = true;
                                    c147236tuA00.A0D = true;
                                    Object objValueOf4 = Boolean.valueOf(zA13);
                                    obj2 = objValueOf4;
                                    if (objValueOf4 != null) {
                                        c147236tuA00.A0H = zA13;
                                        c147236tuA00.A08 = C05A.A0E();
                                        c147236tuA00.A07 = C147286tz.A00;
                                        return new C147296u0(c147236tuA00);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        Preconditions.checkNotNull(obj2);
        throw C0RU.createAndThrow();
    }

    public static Object A02(Object obj, C22383Akj c22383Akj) {
        boolean z;
        String str;
        MediaMessageItem mediaMessageItem = (MediaMessageItem) obj;
        if (mediaMessageItem != null) {
            C7ZS c7zs = MediaViewFragment.A1Z;
            ArrayList arrayList = (ArrayList) c22383Akj.A00;
            Integer num = C0RG.A0Y;
            MediaGridViewFragment mediaGridViewFragment = (MediaGridViewFragment) c22383Akj.A01;
            ThreadKey threadKey = mediaGridViewFragment.A08;
            if (threadKey == null) {
                str = "threadKey";
            } else {
                boolean z2 = mediaGridViewFragment.A0C;
                boolean z3 = mediaGridViewFragment.A0D;
                MediaViewerTheme mediaViewerTheme = mediaGridViewFragment.A06;
                if (mediaViewerTheme == null) {
                    str = "theme";
                } else {
                    z = true;
                    MediaViewFragment mediaViewFragmentA00 = c7zs.A00(null, null, mediaViewerTheme, threadKey, mediaMessageItem, num, null, arrayList, 0, z2, z3, false, true);
                    mediaViewFragmentA00.A0O = mediaGridViewFragment.A0J;
                    if (mediaGridViewFragment.isAdded()) {
                        mediaViewFragmentA00.A1H(mediaGridViewFragment.getChildFragmentManager(), "MediaViewFragment", true);
                    } else {
                        C18960nH.A0E("MediaGridViewFragment", "Fragment not added to activity");
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        z = false;
        return Boolean.valueOf(z);
    }

    public static Object A03(Object obj, C22383Akj c22383Akj) {
        String str;
        QuickPromotionDefinition.ImageParameters imageParameters;
        DIC dic = (DIC) obj;
        C24750yX.A0G(dic, 0);
        C5OD c5od = (C5OD) c22383Akj.A01;
        ThreadSummary threadSummary = (ThreadSummary) c22383Akj.A00;
        AnonymousClass289 anonymousClass289 = C5OD.A0I;
        synchronized (c5od) {
            ThreadKey threadKey = dic.A01;
            ThreadKey threadKey2 = c5od.A0A;
            if (C24750yX.areEqual(threadKey, threadKey2) && !C5OD.A01(c5od, threadKey2)) {
                ProactiveWarningInfo proactiveWarningInfo = dic.A00;
                if (proactiveWarningInfo.A00 == 0) {
                    ((D9C) C273418w.A0D(c5od.A01)).A05(c5od.A00, threadSummary, EnumC113315Th.A0H, proactiveWarningInfo.A02);
                    C74D c74d = new C74D();
                    c74d.A01 = 10001;
                    c74d.A02(proactiveWarningInfo.A08);
                    c74d.A0B = proactiveWarningInfo.A07;
                    QuickPromotionDefinition quickPromotionDefinition = proactiveWarningInfo.A01;
                    if (quickPromotionDefinition == null || (imageParameters = quickPromotionDefinition.imageParams) == null || (str = imageParameters.uri) == null) {
                        str = "ls://circleicon?icon=shield&iconColor=staticwhite&circleColor=gray";
                    }
                    c74d.A0S = str;
                    c74d.A0Y = true;
                    c74d.A07 = new DWM(c5od, proactiveWarningInfo, threadSummary);
                    String str2 = proactiveWarningInfo.A06;
                    if (str2 != null) {
                        c74d.A0E = 0L;
                        c74d.A03(str2);
                        c74d.A02 = 2;
                        c74d.A04(C6FS.A1f.actionName);
                    }
                    String str3 = proactiveWarningInfo.A04;
                    if (str3 != null) {
                        c74d.A0F = 0L;
                        c74d.A05(str3);
                        c74d.A03 = 2;
                        c74d.A06(C6FS.A1e.actionName);
                    }
                    c5od.A09(new C143726nf(AbstractC165627oS.A0o(c5od.A02), new C142566lf(c74d)));
                    C141526ji c141526ji = c5od.A0B;
                    if (c141526ji != null) {
                        c141526ji.A02();
                    }
                    c5od.A0H = true;
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22383Akj c22383Akj) {
        MemoryViewModel memoryViewModel;
        List list = (List) obj;
        B4S b4s = (B4S) c22383Akj.A01;
        C23144Axv c23144AxvA0d = AbstractC22353AkE.A0d(b4s.A0B);
        C24750yX.A0F(list);
        c23144AxvA0d.A01(list);
        MemoryViewModel memoryViewModel2 = b4s.A04;
        if (memoryViewModel2 != null) {
            String str = memoryViewModel2.A0C;
            String str2 = memoryViewModel2.A0D;
            ThreadKey threadKey = memoryViewModel2.A07;
            String str3 = memoryViewModel2.A0E;
            long j = memoryViewModel2.A05;
            String str4 = memoryViewModel2.A0B;
            int i = memoryViewModel2.A02;
            int i2 = memoryViewModel2.A01;
            List list2 = memoryViewModel2.A0I;
            List list3 = memoryViewModel2.A0J;
            long j2 = memoryViewModel2.A06;
            String str5 = memoryViewModel2.A0F;
            String str6 = memoryViewModel2.A0G;
            boolean z = memoryViewModel2.A0L;
            String str7 = memoryViewModel2.A0H;
            long j3 = memoryViewModel2.A04;
            Long l = memoryViewModel2.A0A;
            Integer num = memoryViewModel2.A08;
            Long l2 = memoryViewModel2.A09;
            int i3 = memoryViewModel2.A03;
            boolean z2 = memoryViewModel2.A0O;
            boolean z3 = memoryViewModel2.A0M;
            C24750yX.A0I(str, str2);
            C24750yX.A0G(str4, 5);
            AbstractC165637oT.A1O(list2, list3);
            C24750yX.A0G(str6, 12);
            C24750yX.A0G(list, 20);
            memoryViewModel = new MemoryViewModel(threadKey, num, l, l2, str, str2, str3, str4, str5, str6, str7, list2, list3, list, i, i2, i3, j, j2, j3, z, z2, z3);
        } else {
            memoryViewModel = null;
        }
        b4s.A04 = memoryViewModel;
        AbstractC165617oR.A1Z((Function1) c22383Akj.A00, AbstractC165607oQ.A1b(list));
        return C0Es.A00;
    }

    public static Object A05(Object obj, C22383Akj c22383Akj) {
        MemoryViewModel memoryViewModel;
        List list = (List) obj;
        C24750yX.A0G(list, 0);
        MemoryPostSendViewerFragment memoryPostSendViewerFragment = (MemoryPostSendViewerFragment) c22383Akj.A01;
        MemoryViewModel memoryViewModel2 = memoryPostSendViewerFragment.A06;
        if (memoryViewModel2 != null) {
            String str = memoryViewModel2.A0C;
            String str2 = memoryViewModel2.A0D;
            ThreadKey threadKey = memoryViewModel2.A07;
            String str3 = memoryViewModel2.A0E;
            long j = memoryViewModel2.A05;
            String str4 = memoryViewModel2.A0B;
            int i = memoryViewModel2.A02;
            int i2 = memoryViewModel2.A01;
            List list2 = memoryViewModel2.A0I;
            List list3 = memoryViewModel2.A0J;
            long j2 = memoryViewModel2.A06;
            String str5 = memoryViewModel2.A0F;
            String str6 = memoryViewModel2.A0G;
            boolean z = memoryViewModel2.A0L;
            String str7 = memoryViewModel2.A0H;
            long j3 = memoryViewModel2.A04;
            Long l = memoryViewModel2.A0A;
            Integer num = memoryViewModel2.A08;
            Long l2 = memoryViewModel2.A09;
            int i3 = memoryViewModel2.A03;
            boolean z2 = memoryViewModel2.A0O;
            boolean z3 = memoryViewModel2.A0M;
            C18O.A1K(str, 0, str2);
            C24750yX.A0G(str4, 5);
            AbstractC165637oT.A1O(list2, list3);
            C24750yX.A0G(str6, 12);
            memoryViewModel = new MemoryViewModel(threadKey, num, l, l2, str, str2, str3, str4, str5, str6, str7, list2, list3, list, i, i2, i3, j, j2, j3, z, z2, z3);
        } else {
            memoryViewModel = null;
        }
        memoryPostSendViewerFragment.A06 = memoryViewModel;
        AnonymousClass469 anonymousClass469 = memoryPostSendViewerFragment.A0H;
        final Function0 function0 = (Function0) c22383Akj.A00;
        anonymousClass469.execute(new Runnable(function0) { // from class: X.Ddj
            public static final String __redex_internal_original_name = "MemoryPostSendViewerFragment$sam$java_lang_Runnable$0";
            public final /* synthetic */ Function0 A00;

            {
                C24750yX.A0G(function0, 1);
                this.A00 = function0;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.A00.invoke();
            }
        });
        return C0Es.A00;
    }

    public static Object A06(Object obj, C22383Akj c22383Akj) {
        MemoryViewModel memoryViewModel;
        List list = (List) obj;
        MemoryPostSendViewerFragment memoryPostSendViewerFragment = (MemoryPostSendViewerFragment) c22383Akj.A01;
        MemoryViewModel memoryViewModel2 = memoryPostSendViewerFragment.A06;
        if (memoryViewModel2 != null) {
            C24750yX.A0F(list);
            String str = memoryViewModel2.A0C;
            String str2 = memoryViewModel2.A0D;
            ThreadKey threadKey = memoryViewModel2.A07;
            String str3 = memoryViewModel2.A0E;
            long j = memoryViewModel2.A05;
            String str4 = memoryViewModel2.A0B;
            int i = memoryViewModel2.A02;
            int i2 = memoryViewModel2.A01;
            List list2 = memoryViewModel2.A0I;
            List list3 = memoryViewModel2.A0J;
            long j2 = memoryViewModel2.A06;
            String str5 = memoryViewModel2.A0F;
            String str6 = memoryViewModel2.A0G;
            boolean z = memoryViewModel2.A0L;
            String str7 = memoryViewModel2.A0H;
            long j3 = memoryViewModel2.A04;
            Long l = memoryViewModel2.A0A;
            Integer num = memoryViewModel2.A08;
            Long l2 = memoryViewModel2.A09;
            int i3 = memoryViewModel2.A03;
            boolean z2 = memoryViewModel2.A0O;
            boolean z3 = memoryViewModel2.A0M;
            C24750yX.A0I(str, str2);
            C24750yX.A0G(str4, 5);
            AbstractC165637oT.A1O(list2, list3);
            C24750yX.A0G(str6, 12);
            C24750yX.A0G(list, 20);
            memoryViewModel = new MemoryViewModel(threadKey, num, l, l2, str, str2, str3, str4, str5, str6, str7, list2, list3, list, i, i2, i3, j, j2, j3, z, z2, z3);
        } else {
            memoryViewModel = null;
        }
        memoryPostSendViewerFragment.A06 = memoryViewModel;
        AbstractC22352AkD.A1R(c22383Akj.A00);
        return C0Es.A00;
    }

    public static Object A07(C22383Akj c22383Akj) {
        String str;
        C25159BrQ c25159BrQ = (C25159BrQ) c22383Akj.A01;
        C41681s6 c41681s6 = ((C2H4) c22383Akj.A00).A00;
        AbstractC272018e.A05(68401);
        Context contextA00 = C41681s6.A00(c41681s6);
        MigColorScheme migColorScheme = c25159BrQ.A03;
        C24750yX.A0I(contextA00, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(contextA00, migColorScheme);
        DDF.A04(c23061AwO, c25159BrQ, 106, 2132018728);
        c23061AwO.A0B(null, 2132018725);
        PeerDevice peerDevice = c25159BrQ.A00;
        Integer numA01 = peerDevice.A01();
        c23061AwO.A0P((numA01 == C0RG.A00 || (str = peerDevice.A0C) == null) ? AbstractC22353AkE.A0w(c41681s6, 2132030648) : StringLocaleUtil.A00(c41681s6.A0P(2132030647), AbstractC26226CZi.A00(numA01), str));
        c23061AwO.A0J(StringLocaleUtil.A00(c41681s6.A0P(2132030651), c41681s6.A0P(2132018603)));
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
        dialogInterfaceC37358HogA0L.show();
        Button button = dialogInterfaceC37358HogA0L.A00.A0K;
        if (button != null) {
            AbstractC22355AkG.A16(button, migColorScheme);
        }
        Button button2 = dialogInterfaceC37358HogA0L.A00.A0I;
        if (button2 != null) {
            AbstractC22355AkG.A16(button2, migColorScheme);
        }
        return C0Es.A00;
    }

    public static Object A08(C22383Akj c22383Akj) {
        C22710AqA c22710AqAA00;
        CO4 co4;
        C25036BpR c25036BpR = (C25036BpR) c22383Akj.A01;
        long j = C25036BpR.A06;
        FbUserSession fbUserSession = c25036BpR.A00;
        Context contextA0B = AbstractC22353AkE.A0B(c22383Akj.A00);
        HighlightsFeedContent highlightsFeedContent = c25036BpR.A04;
        CLU cluA00 = AbstractC27691D0a.A00(highlightsFeedContent);
        if (cluA00 != null) {
            int iOrdinal = cluA00.ordinal();
            if (iOrdinal == 1 || iOrdinal == 0) {
                C22710AqA.A06(CO4.A0N, null, c25036BpR.A03.A00(contextA0B), null, highlightsFeedContent);
                String str = highlightsFeedContent.A0N;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC27692D0b.A00(contextA0B, fbUserSession, EnumC93794aH.A1V, str);
            } else {
                if (iOrdinal == 2) {
                    c22710AqAA00 = c25036BpR.A03.A00(contextA0B);
                    co4 = CO4.A09;
                } else if (iOrdinal == 6) {
                    c22710AqAA00 = c25036BpR.A03.A00(contextA0B);
                    co4 = CO4.A0C;
                }
                C22710AqA.A06(co4, null, c22710AqAA00, null, highlightsFeedContent);
                AbstractC27692D0b.A01(c25036BpR.A02, highlightsFeedContent, null, true);
            }
        }
        return C0Es.A00;
    }

    public static Object A09(C22383Akj c22383Akj) {
        Integer[] numArr = {Integer.valueOf(CLU.A0C.value), Integer.valueOf(CLU.A05.value), Integer.valueOf(CLU.A0N.value), Integer.valueOf(CLU.A0A.value)};
        Bs4 bs4 = (Bs4) c22383Akj.A01;
        HighlightsFeedContent highlightsFeedContent = bs4.A07;
        if (AbstractC061004r.A0I(Integer.valueOf(highlightsFeedContent.A01), numArr)) {
            C22710AqA.A06(CO4.A0C, null, bs4.A06.A00(((C2H4) c22383Akj.A00).A00.A0C), null, highlightsFeedContent);
        }
        DB4.A04(bs4.A05, highlightsFeedContent);
        return C0Es.A00;
    }

    public static Object A0A(C22383Akj c22383Akj) {
        ThreadSummary threadSummaryA05;
        EnumC113335Tj enumC113335TjA00;
        C9LG c9lg = (C9LG) c22383Akj.A01;
        C479229a c479229a = (C479229a) c22383Akj.A00;
        C181488gO c181488gO = c9lg.A04;
        C0X0 c0x0 = c9lg.A00;
        FbUserSession fbUserSession = c9lg.A01;
        C273418w c273418wA00 = C273318u.A00(67969);
        C273418w c273418wA01 = C273318u.A01(AbstractC480329m.A00(c479229a), 65696);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 16671);
        if (C0A8.A01(c0x0) && (enumC113335TjA00 = ((C113325Ti) C273418w.A0D(c273418wA00)).A00(fbUserSession, (threadSummaryA05 = ((C36611i3) C273418w.A0D(c273418wA02)).A05(c181488gO.A03.A0V)), C0RG.A0C)) != null) {
            ((HRJ) C273418w.A0D(c273418wA01)).DA0(c0x0, fbUserSession, enumC113335TjA00, threadSummaryA05, EnumC113315Th.A0F);
        }
        return C0Es.A00;
    }

    public static C22383Akj A0B(Object obj, Object obj2, int i) {
        return new C22383Akj(i, obj, obj2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Executor executorA0E;
        Runnable runnableC28738Dfz;
        Integer num;
        Context context;
        Integer num2;
        AbstractC27805D5f ceb;
        switch (this.f864$t) {
            case 0:
                AbstractC22359AkK.A0c().A01(((C24107BaS) this.A01).A00, C0RG.A0C, C0RG.A01);
                return C0Es.A00;
            case 1:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                C24107BaS c24107BaS = (C24107BaS) this.A01;
                FbUserSession fbUserSession = c24107BaS.A00;
                C52082Sn c52082Sn = c24107BaS.A01;
                c4b5.A00();
                AbstractC22359AkK.A0c().A01(fbUserSession, C0RG.A0C, C0RG.A0N);
                c52082Sn.A07(false);
                return C0Es.A00;
            case 2:
                C25161BrS c25161BrS = (C25161BrS) this.A01;
                GCR gcr = (GCR) AbstractC165617oR.A0o(this.A00);
                BQH bqh = c25161BrS.A01;
                gcr.A01(FMO.QUICKSILVER, EnumC56834SXw.A02, bqh.A03, bqh.A02);
                return C0Es.A00;
            case 3:
                C24888Bn3 c24888Bn3 = (C24888Bn3) this.A01;
                context = ((C2H4) this.A00).A00.A0C;
                num2 = C0RG.A0N;
                ceb = new CEB(c24888Bn3);
                Me3.A00(context, ceb, num2);
                return C0Es.A00;
            case 4:
                C24235BcW c24235BcW = (C24235BcW) this.A01;
                context = ((C2H4) this.A00).A00.A0C;
                num2 = c24235BcW.A02;
                ceb = c24235BcW.A01;
                Me3.A00(context, ceb, num2);
                return C0Es.A00;
            case 5:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                View.OnClickListener onClickListener = ((C24236BcX) this.A01).A00;
                View viewA00 = c4b5A0F.A00();
                if (onClickListener != null) {
                    onClickListener.onClick(viewA00);
                }
                return C0Es.A00;
            case 6:
                E9B e9b = (E9B) obj;
                C24750yX.A0G(e9b, 0);
                List list = (List) this.A00;
                C29870Dzp c29870Dzp = C29870Dzp.A00;
                Object obj2 = this.A01;
                e9b.Bcp(new C28926Dj1(list, (Function1) c29870Dzp, 8), new C28926Dj1(list, (Function1) C28938DjE.A00, 9), AbstractC58461THe.A01(new C28927Dj2(obj2, list, 0), 802480018, true), list.size());
                return C0Es.A00;
            case 7:
                C24761Bl0 c24761Bl0 = (C24761Bl0) this.A01;
                C22710AqA c22710AqAA00 = c24761Bl0.A04.A00(AbstractC22355AkG.A08(this.A00));
                HighlightsFeedContent highlightsFeedContent = c24761Bl0.A05;
                C22710AqA.A06(CO4.A08, null, c22710AqAA00, null, highlightsFeedContent);
                DB4.A04(c24761Bl0.A02, highlightsFeedContent);
                return C0Es.A00;
            case 8:
                C273418w c273418w = (C273418w) this.A00;
                long j = C25202BsE.A0H;
                C22710AqA c22710AqAA002 = ((C22711AqC) C273418w.A0D(c273418w)).A00(((C479229a) this.A01).A06.A0C);
                synchronized (c22710AqAA002) {
                    c22710AqAA002.A01 = true;
                }
                return C0Es.A00;
            case 9:
            case 12:
                return C0Es.A00;
            case 10:
                C479229a c479229a = (C479229a) this.A00;
                C25110Bqd c25110Bqd = (C25110Bqd) this.A01;
                long j2 = C25110Bqd.A0A;
                c25110Bqd.A04.A00(c479229a.A06.A0C).A0D();
                return C0Es.A00;
            case 11:
                return A08(this);
            case 13:
                return A09(this);
            case 14:
                C208549vb c208549vb = (C208549vb) obj;
                C24750yX.A0G(c208549vb, 0);
                Bs4 bs4 = (Bs4) this.A01;
                return Boolean.valueOf(Bs4.A06(((C479229a) this.A00).A06, c208549vb, bs4, bs4.A07));
            case 15:
            case 16:
            default:
                C25222BsZ c25222BsZ = (C25222BsZ) this.A01;
                C22710AqA c22710AqAA003 = c25222BsZ.A03.A00(((InterfaceC881248q) this.A00).AgU().A0C);
                HighlightsFeedContent highlightsFeedContent2 = c25222BsZ.A05;
                CO4 co4 = CO4.A0M;
                HighlightsAttachmentContent highlightsAttachmentContent = c25222BsZ.A04;
                C22710AqA.A06(co4, null, c22710AqAA003, highlightsAttachmentContent, highlightsFeedContent2);
                c25222BsZ.A02.A01(null, highlightsAttachmentContent, highlightsFeedContent2);
                MemoryViewModel memoryViewModel = (MemoryViewModel) highlightsFeedContent2.A0q.getValue();
                if (memoryViewModel != null) {
                    C120065lK.A02(AbstractC22358AkJ.A0h(), memoryViewModel, 6L, 6L, false);
                }
                return C0Es.A00;
            case 17:
                throw AnonymousClass001.A0R("highlightsContentListener");
            case 18:
                throw AnonymousClass001.A0R("highlightsLoggerScopedProvider");
            case 19:
                throw AnonymousClass001.A0R("highlightsLoggerScopedProvider");
            case 20:
                C0Ma c0Ma = (C0Ma) obj;
                C24750yX.A0G(c0Ma, 0);
                c0Ma.A09((AbstractC09640Lv) this.A01, "item_container");
                c0Ma.A09((AbstractC09640Lv) this.A00, "action_info");
                return c0Ma;
            case 21:
                C0Ma c0Ma2 = (C0Ma) obj;
                C24750yX.A0G(c0Ma2, 0);
                B24 b24 = new B24();
                b24.A06("elapsed_time_ms", Long.valueOf(C22710AqA.A00((C22710AqA) this.A01)));
                c0Ma2.A09(b24, "surface_info");
                return ((Function1) this.A00).invoke(c0Ma2);
            case 22:
                C56332fO c56332fOA0F = AbstractC22356AkH.A0F(obj);
                C22710AqA.A02(c56332fOA0F, (CO2) this.A00, null, null, null);
                C22710AqA.A01(c56332fOA0F, CO4.A0B, null, null, null);
                return c56332fOA0F;
            case 23:
                C56332fO c56332fOA0F2 = AbstractC22356AkH.A0F(obj);
                C22710AqA.A02(c56332fOA0F2, (CO2) this.A00, null, null, null);
                C22710AqA.A01(c56332fOA0F2, CO4.A0F, EnumC26013CNn.COMPOSER_QUICK_REACT, null, null);
                return c56332fOA0F2;
            case 24:
                C56332fO c56332fOA0F3 = AbstractC22356AkH.A0F(obj);
                C22710AqA.A03(c56332fOA0F3, null, (HighlightsFeedContent) this.A00);
                C22710AqA.A01(c56332fOA0F3, CO4.A0D, null, null, null);
                return c56332fOA0F3;
            case 25:
                C56332fO c56332fOA0F4 = AbstractC22356AkH.A0F(obj);
                C22710AqA.A02(c56332fOA0F4, (CO2) this.A00, null, null, null);
                return c56332fOA0F4;
            case 26:
                C30501Oc c30501OcA0f = AbstractC22356AkH.A0f(obj);
                C30511Od c30511Od = C30511Od.A00;
                c30501OcA0f.A00(c30511Od);
                c30501OcA0f.A00(c30511Od);
                c30501OcA0f.A00((C39601o4) this.A00);
                c30501OcA0f.A00(c30511Od);
                InboxEventsConfigProviderImpl inboxEventsConfigProviderImpl = (InboxEventsConfigProviderImpl) this.A01;
                c30501OcA0f.A00(new C39631o8());
                c30501OcA0f.A00(c30511Od);
                c30501OcA0f.A00(c30511Od);
                FbUserSession fbUserSession2 = inboxEventsConfigProviderImpl.A01;
                c30501OcA0f.A00(new C39641oA(fbUserSession2));
                c30501OcA0f.A00(c30511Od);
                c30501OcA0f.A00(c30511Od);
                c30501OcA0f.A00(new C39651oB(fbUserSession2));
                c30501OcA0f.A00(c30511Od);
                c30501OcA0f.A00(new C39661oC(fbUserSession2));
                c30501OcA0f.A00(c30511Od);
                c30501OcA0f.A00(new C39671oD(fbUserSession2));
                AbstractC22360AkL.A1L(c30501OcA0f, c30511Od);
                return C0Es.A00;
            case 27:
                StoryReactionJewelActionHandler storyReactionJewelActionHandler = (StoryReactionJewelActionHandler) this.A01;
                ((Handler) C273418w.A0D(storyReactionJewelActionHandler.A02)).post(new RunnableC28805Dh4((Intent) obj, (C273418w) this.A00, storyReactionJewelActionHandler));
                return C0Es.A00;
            case 28:
                C4b5 c4b5A0F2 = AbstractC165617oR.A0F(obj);
                C120615mJ c120615mJ = (C120615mJ) this.A01;
                B0O b0o = new B0O();
                AbstractC22352AkD.A1A(EnumC81693qi.A1F, b0o);
                GS7.A02(b0o);
                EOX eoxA01 = AbstractC22359AkK.A0f().A01(c4b5A0F2.A00(), c120615mJ.A07);
                eoxA01.A04.add(2132028771).setOnMenuItemClickListener(new DEg(this.A00, c120615mJ, 1));
                eoxA01.A01();
                return C0Es.A00;
            case 29:
                return A00(obj);
            case 30:
                return A03(obj, this);
            case 31:
                return A0A(this);
            case 32:
                C27572Cxq c27572Cxq = ((C24377Beo) this.A01).A01;
                AbstractC165607oQ.A1O(((C2H4) this.A00).A00);
                c27572Cxq.A00();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ThreadSummary threadSummary = ((ThreadSummaryDataModel) obj).A00;
                if (threadSummary != null && (num = threadSummary.A1R) != null && num.intValue() == 1) {
                    C3ED.A00((Activity) this.A00, true);
                    ((AuthLockChatState) C273418w.A0D(((DaR) this.A01).A02)).A02.set(C24Z.A02);
                }
                return C0Es.A00;
            case 34:
                String strA0v = AbstractC22356AkH.A0v(obj);
                ((C39590Irg) this.A01).A05.invoke();
                AbstractC26432CdN.A00((C4H5) this.A00, strA0v);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C25131Bqy c25131Bqy = (C25131Bqy) this.A01;
                C142506lZ c142506lZ = c25131Bqy.A0A;
                Collection collectionA03 = c142506lZ.A03();
                if (collectionA03.size() == 1) {
                    GalleryMediaItem galleryMediaItem = (GalleryMediaItem) collectionA03.iterator().next();
                    String strA0r = AbstractC93744aC.A0r(c25131Bqy.A08.getText().toString());
                    boolean zA01 = AbstractC131636Hp.A01();
                    boolean zA1Y = AbstractC165627oS.A1Y((C2JG) this.A00);
                    if (strA0r.length() <= 0) {
                        strA0r = null;
                    }
                    AbstractC167517se.A02(c25131Bqy.A05, AbstractC22363AkO.A0b(galleryMediaItem, strA0r, zA01, zA1Y));
                    c142506lZ.A04();
                }
                return C0Es.A00;
            case 36:
                return A01(obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                executorA0E = (Executor) AbstractC165617oR.A0o(this.A01);
                runnableC28738Dfz = new RunnableC28735Dfw((Bundle) this.A00, (Message) obj);
                executorA0E.execute(runnableC28738Dfz);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A02(obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                int iA01 = AnonymousClass001.A01(obj);
                KCQ kcq = (KCQ) this.A01;
                kcq.A0Q = C18O.A1T(iA01);
                executorA0E = kcq.A0I;
                runnableC28738Dfz = new RunnableC28736Dfx((FbUserSession) this.A00, kcq);
                executorA0E.execute(runnableC28738Dfz);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                GTB gtbA0W = AbstractC22359AkK.A0W();
                C24505Bgs c24505Bgs = (C24505Bgs) this.A01;
                gtbA0W.A0D(((C479229a) this.A00).A06.A0C, c24505Bgs.A03.A01, c24505Bgs.A00, EnumC93794aH.A0k);
                AbstractC189058vW abstractC189058vW = (AbstractC189058vW) c24505Bgs.A04.getValue();
                if (abstractC189058vW != null) {
                    abstractC189058vW.A00(0, 26, "attribution_link");
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                Context contextA09 = AbstractC165617oR.A09(this.A00);
                Intent intentA0E = C18N.A0E(contextA09, MemoriesConsentActivity.class);
                intentA0E.putExtra("consent_entrypoint", 10L);
                AbstractC10200Or.A09(contextA09, intentA0E);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((Function1) this.A00).invoke(((C25165BrW) this.A01).A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A05(obj, this);
            case 44:
                return A06(obj, this);
            case 45:
                MemoryPresendViewerFragment memoryPresendViewerFragment = (MemoryPresendViewerFragment) this.A01;
                AbstractC22353AkE.A0d(memoryPresendViewerFragment.A0M).A02.observe((LifecycleOwner) obj, new DGE(this.A00, memoryPresendViewerFragment, 5));
                return C0Es.A00;
            case 46:
                return A04(obj, this);
            case 47:
                C25744CBi c25744CBi = (C25744CBi) obj;
                C24750yX.A0G(c25744CBi, 0);
                C77 c77 = (C77) this.A01;
                c77.A04 = c25744CBi;
                c25744CBi.addResultCallback(C22463Am3.A00(this.A00, c77, 58));
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                boolean zA1U = AnonymousClass001.A1U(obj);
                executorA0E = C273418w.A0E(((C27642CzD) this.A01).A04);
                runnableC28738Dfz = new RunnableC28738Dfz((C26928Clr) this.A00, zA1U);
                executorA0E.execute(runnableC28738Dfz);
                return C0Es.A00;
            case 49:
                return A07(this);
        }
    }
}
