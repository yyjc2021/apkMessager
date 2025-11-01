package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryCreationLoggerData;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ArtPickerCategory;
import com.facebook.messaging.montage.model.art.ArtPickerSection;
import com.facebook.messaging.montage.model.art.CompositionInfo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collections;

/* renamed from: X.Jzl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnClickListenerC42228Jzl implements View.OnClickListener {
    public final C44C A00;
    public final /* synthetic */ C37491Hrm A01;

    public ViewOnClickListenerC42228Jzl(C44C c44c, C37491Hrm c37491Hrm) {
        this.A01 = c37491Hrm;
        this.A00 = c44c;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0139  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        int i;
        JN6 jn6;
        C2KS c2ks;
        JYV jyv;
        JYV jyv2;
        int iA05 = C0DX.A05(876504967);
        int iA03 = this.A00.A03();
        C37491Hrm c37491Hrm = this.A01;
        if (c37491Hrm.A00 == null || iA03 < 0) {
            i = -1261127446;
        } else {
            ArtPickerSection artPickerSection = c37491Hrm.A01;
            if (artPickerSection == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A0B(1716149574, iA05);
                throw illegalStateExceptionA0O;
            }
            ArtPickerCategory artPickerCategory = artPickerSection.A00;
            if (artPickerCategory != null) {
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll(artPickerSection.A01);
                builder.addAll(c37491Hrm.A02);
                ImmutableList immutableListA02 = C1C4.A02(builder, c37491Hrm.A03);
                ArtPickerSection artPickerSection2 = new ArtPickerSection();
                artPickerSection2.A00 = artPickerCategory;
                Preconditions.checkNotNull(immutableListA02);
                artPickerSection2.A01 = immutableListA02;
                ArtItem artItemA0J = c37491Hrm.A0J(iA03);
                if (artItemA0J != null && (jn6 = c37491Hrm.A00) != null) {
                    JNO jno = (JNO) AbstractC272018e.A05(114806);
                    C37627Hu0 c37627Hu0 = jn6.A00;
                    FbUserSession fbUserSession = c37627Hu0.A05;
                    C6HV c6hv = c37627Hu0.A0I;
                    C24750yX.A0G(c6hv, 2);
                    EnumC39884IwT enumC39884IwT = artItemA0J.A01;
                    EnumC39878IwN enumC39878IwN = artItemA0J.A03;
                    C40974Ja4 c40974Ja4 = (C40974Ja4) C273418w.A0D(jno.A00);
                    C2KN c2kn = C2KN.A0T;
                    C2KO c2ko = C2KO.A18;
                    if (enumC39884IwT != null) {
                        int iOrdinal = enumC39884IwT.ordinal();
                        if (iOrdinal == 3) {
                            c2ks = C2KS.A02;
                        } else if (iOrdinal == 0) {
                            c2ks = C2KS.A0h;
                        } else if (iOrdinal == 2) {
                            c2ks = C2KS.A0V;
                        } else if (iOrdinal == 1) {
                            c2ks = C2KS.A12;
                        } else {
                            if (iOrdinal != 4) {
                                throw C18N.A16();
                            }
                            c2ks = C2KS.A06;
                        }
                    } else if (enumC39878IwN != null) {
                        int iOrdinal2 = enumC39878IwN.ordinal();
                        if (iOrdinal2 == 2) {
                            c2ks = C2KS.A09;
                        } else if (iOrdinal2 == 0) {
                            c2ks = C2KS.A0P;
                        } else if (iOrdinal2 == 1) {
                            c2ks = C2KS.A0y;
                        } else if (iOrdinal2 == 4) {
                            c2ks = C2KS.A18;
                        } else {
                            if (iOrdinal2 != 3) {
                                throw C18N.A16();
                            }
                            c2ks = C2KS.A05;
                        }
                    } else {
                        c2ks = C2KS.A0s;
                    }
                    c40974Ja4.A01(null, c2kn, c2ko, c2ks, c6hv, null);
                    JN0 jn0 = c37627Hu0.A0G;
                    if (jn0 != null && artItemA0J.A00 == null) {
                        C41707JmA c41707JmA = jn0.A00;
                        if (c41707JmA.A0J != null) {
                            c41707JmA.A01();
                            JVM jvm = c41707JmA.A0J;
                            if (jvm != null) {
                                EnumC39878IwN enumC39878IwN2 = artItemA0J.A03;
                                if (enumC39878IwN2 == null || enumC39878IwN2 != EnumC39878IwN.LOCATION || (jyv2 = jvm.A00.A0T) == null) {
                                    EnumC39884IwT enumC39884IwT2 = artItemA0J.A01;
                                    if (enumC39884IwT2 == EnumC39884IwT.MUSIC) {
                                        JYV jyv3 = jvm.A00.A0T;
                                        if (jyv3 != null) {
                                            C42349K4c.A0F(jyv3.A00);
                                        } else {
                                            C42041JuR c42041JuR = jvm.A00;
                                            CompositionInfo compositionInfoA00 = ((JWB) c42041JuR.A0M.get()).A00(artPickerSection2, artItemA0J);
                                            String str = artItemA0J.A09;
                                            c42041JuR.A0g.A02(EnumC32521FNx.CLICK, c42041JuR.A0e.toString(), artPickerSection2.A00.A02, str);
                                            c42041JuR.A0p(artItemA0J, compositionInfoA00, null, false);
                                        }
                                    } else if (enumC39884IwT2 == EnumC39884IwT.APP_SWITCH_TO_FACEBOOK && (jyv = jvm.A00.A0T) != null) {
                                        C42349K4c c42349K4c = jyv.A00;
                                        CallerContext callerContext = C42349K4c.A1j;
                                        C41951JsL c41951JsLA0l = AbstractC36437HSs.A0l(c42349K4c);
                                        C6HV c6hv2 = c42349K4c.A16.A01.A0A;
                                        c42349K4c.A0F.get();
                                        C42041JuR c42041JuR2 = c42349K4c.A11;
                                        MessengerStoryCreationLoggerData messengerStoryCreationLoggerDataA02 = C41951JsL.A02(c42041JuR2.A0n, C42041JuR.A07(c42041JuR2), C42349K4c.A00(c42349K4c));
                                        C24750yX.A0G(c6hv2, 1);
                                        C41951JsL.A00(c41951JsLA0l).A01(EnumC81693qi.A1G, c2kn, C2KO.A19, C2KS.A06, c6hv2, messengerStoryCreationLoggerDataA02);
                                        C42349K4c.A0L(c42349K4c, false);
                                    }
                                } else {
                                    jyv2.A00(artItemA0J, artPickerSection2.A00, Collections.EMPTY_MAP);
                                }
                            }
                        }
                        if (!AbstractC40428JDx.A00(artItemA0J) || AbstractC1277960g.A00(fbUserSession)) {
                            Context context = c37627Hu0.A04;
                            C24750yX.A0C(context);
                            C37528HsN c37528HsN = (C37528HsN) C28231Dh.A01(context, 114802);
                            C24750yX.A0G(fbUserSession, 0);
                            C37528HsN.A01(fbUserSession, new C41896JrH(c37528HsN, artItemA0J), c37528HsN);
                        }
                    }
                }
            }
            i = 1842850557;
        }
        C0DX.A0B(i, iA05);
    }
}
