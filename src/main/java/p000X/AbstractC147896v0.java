package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6v0 */
/* loaded from: classes4.dex */
public abstract class AbstractC147896v0 {
    @NeverInline
    public static final EnumC131556Ha A00(C6HZ c6hz) {
        return c6hz.ordinal() != 1 ? EnumC131556Ha.A03 : EnumC131556Ha.A05;
    }

    public static final EnumC131566Hd A01(Context context, FbUserSession fbUserSession, C6HV c6hv) {
        return (!A0B(fbUserSession, c6hv) || A0A(context)) ? EnumC131566Hd.A03 : EnumC131566Hd.A02;
    }

    public static final MontageComposerFragmentParams A02(Context context, C81463qK c81463qK, C6HZ c6hz, C6HV c6hv) {
        C18Q.A0W(c6hz, c81463qK, context);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        J7G j7g = (J7G) AbstractC29061Hl.A06(fbUserSessionA08, 101167);
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0O = null;
        builder.A0D = C6HY.A06;
        builder.A0E = c6hv;
        builder.A04(A06(fbUserSessionA08, c81463qK, j7g, c6hv));
        builder.A0A = c6hz;
        builder.A0Z = true;
        builder.A0Y = true;
        builder.A03(A05(fbUserSessionA08, c81463qK, j7g, c6hv));
        builder.A07 = A00(c6hz);
        C147906v1 c147906v1 = new C147906v1(MediaPickerEnvironment.A0Q);
        c147906v1.A0O = true;
        c147906v1.A0L = true;
        c147906v1.A0C = true;
        builder.A02 = new MediaPickerEnvironment(c147906v1);
        EnumC131566Hd enumC131566HdA01 = A01(context, fbUserSessionA08, c6hv);
        C24750yX.A0G(enumC131566HdA01, 0);
        builder.A09 = enumC131566HdA01;
        return builder.A00();
    }

    public static final MontageComposerFragmentParams A03(C6HV c6hv, MediaResource mediaResource, String str) {
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0E = c6hv;
        builder.A0A = C6HZ.A05;
        builder.A04(AnonymousClass001.A0t());
        builder.A0G = mediaResource;
        builder.A0b = true;
        builder.A0D = C6HY.A06;
        builder.A0O = str;
        return builder.A00();
    }

    public static final ImmutableList A04(FbUserSession fbUserSession, ThreadSummary threadSummary, C81463qK c81463qK, C6HV c6hv) {
        ThreadKey threadKey;
        return (threadSummary == null || (threadKey = threadSummary.A0i) == null || threadKey.A16() != C24750yX.A0V(fbUserSession, c81463qK)) ? A08(c81463qK, c6hv) : AbstractC93734aB.A0y(EnumC131556Ha.A05);
    }

    public static final ImmutableList A05(FbUserSession fbUserSession, C81463qK c81463qK, J7G j7g, C6HV c6hv) {
        AbstractC93754aD.A1K(fbUserSession, j7g);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (c81463qK.A0C(c6hv) && c6hv != C6HV.A03 && !j7g.A00(fbUserSession, c6hv)) {
            builder.add((Object) EnumC131556Ha.A07);
        }
        builder.add((Object) EnumC131556Ha.A05);
        builder.add((Object) EnumC131556Ha.A02);
        if (C18N.A1X(C81463qK.A00(c81463qK), 2342157112320532584L)) {
            builder.add((Object) EnumC131556Ha.A06);
        }
        builder.add((Object) EnumC131556Ha.A09);
        return C1C4.A01(builder);
    }

    public static final ImmutableList A06(FbUserSession fbUserSession, C81463qK c81463qK, J7G j7g, C6HV c6hv) {
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) C6HZ.A04);
        if (C18N.A1X(C81463qK.A00(c81463qK), 2342157112320270436L)) {
            builder.add((Object) C6HZ.A02);
        }
        if (!j7g.A00(fbUserSession, c6hv)) {
            builder.add((Object) C6HZ.A06);
        }
        return C1C4.A01(builder);
    }

    public static final ImmutableList A07(C81463qK c81463qK) {
        C24750yX.A0G(c81463qK, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.add((Object) C6HZ.A04);
        if (((MobileConfigUnsafeContext) C81463qK.A00(c81463qK)).Ac4(2342157112320270436L)) {
            builder.add((Object) C6HZ.A02);
        }
        builder.add((Object) C6HZ.A06);
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        return immutableListBuild;
    }

    public static final ImmutableList A08(C81463qK c81463qK, C6HV c6hv) {
        C24750yX.A0G(c81463qK, 1);
        ImmutableList.Builder builder = ImmutableList.builder();
        if (c81463qK.A0C(c6hv)) {
            builder.add((Object) EnumC131556Ha.A07);
        }
        builder.add((Object) EnumC131556Ha.A05);
        builder.add((Object) EnumC131556Ha.A02);
        if (C18N.A1X(C81463qK.A00(c81463qK), 2342157112320532584L)) {
            builder.add((Object) EnumC131556Ha.A06);
        }
        builder.add((Object) EnumC131556Ha.A09);
        return C1C4.A01(builder);
    }

    public static final void A09(C7XX c7xx) {
        JTD jtd = c7xx.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = jtd.A03;
        c1ye.A05("messaging.montage.composer.fbhomebase.MontageFbHomebaseLauncherSpec", "shouldAutoExposeHomebase");
        try {
            if (JTD.A00(jtd)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.montage.composer.fbhomebase.impl.MontageFbHomebaseLauncherImpl", "shouldAutoExposeHomebase");
                try {
                    try {
                        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 2342157790926152494L)) {
                            JTD jtd2 = c7xx.A00.A00;
                            atomicIntegerA15.getAndIncrement();
                            c1ye = jtd2.A03;
                            c1ye.A05("messaging.montage.composer.fbhomebase.MontageFbHomebaseLauncherSpec", "logHomebaseExposure");
                            try {
                                if (JTD.A00(jtd2)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.montage.composer.fbhomebase.impl.MontageFbHomebaseLauncherImpl", "logHomebaseExposure");
                                    try {
                                        try {
                                            ((MobileConfigUnsafeContext) C1CO.A08()).Bfl(36314781711409961L);
                                            C18P.A18(c1ye);
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } finally {
                                    }
                                }
                            } finally {
                            }
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } finally {
                }
            }
        } finally {
        }
    }

    public static final boolean A0A(Context context) {
        JTD jtd = C7XX.A00(AbstractC93764aE.A08(context)).A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = jtd.A03;
        c1ye.A05("messaging.montage.composer.fbhomebase.MontageFbHomebaseLauncherSpec", "isFbHomebaseEnabled");
        try {
            if (!JTD.A00(jtd)) {
                return true;
            }
            atomicIntegerA15.getAndIncrement();
            c1ye.A04("messaging.montage.composer.fbhomebase.impl.MontageFbHomebaseLauncherImpl", "isFbHomebaseEnabled");
            try {
                try {
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                    C1DO c1do = C1DO.A0A;
                    if (C18N.A1V(c1do, interfaceC90164IoA082, 2342157790926152494L)) {
                        c1do = C1DO.A09;
                    }
                    return !C18N.A1V(c1do, interfaceC90164IoA08, 36314781711409961L);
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

    public static final boolean A0B(FbUserSession fbUserSession, C6HV c6hv) {
        C1YE c1ye;
        boolean zA1V;
        C24750yX.A0G(fbUserSession, 0);
        if (c6hv != null) {
            C7XX c7xxA00 = C7XX.A00(fbUserSession);
            try {
                switch (c6hv.ordinal()) {
                    case 2:
                        A09(c7xxA00);
                        JTD jtd = c7xxA00.A00.A00;
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        c1ye = jtd.A03;
                        c1ye.A05("messaging.montage.composer.fbhomebase.MontageFbHomebaseLauncherSpec", "isFbHomebaseEnabledForInboxMontageUnitItemEntryPoint");
                        if (JTD.A00(jtd)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.montage.composer.fbhomebase.impl.MontageFbHomebaseLauncherImpl", "isFbHomebaseEnabledForInboxMontageUnitItemEntryPoint");
                            try {
                                try {
                                    zA1V = C18N.A1V(C1DO.A0A, C1CO.A08(), 36314781714096951L);
                                    C18P.A18(c1ye);
                                    return zA1V;
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (Throwable th) {
                                C18P.A18(c1ye);
                                throw th;
                            }
                        }
                        return false;
                    case 3:
                        A09(c7xxA00);
                        JTD jtd2 = c7xxA00.A00.A00;
                        AtomicInteger atomicIntegerA152 = C18N.A15();
                        c1ye = jtd2.A03;
                        c1ye.A05("messaging.montage.composer.fbhomebase.MontageFbHomebaseLauncherSpec", "isFbHomebaseEnabledForChatHeadEntryPoint");
                        if (JTD.A00(jtd2)) {
                            atomicIntegerA152.getAndIncrement();
                            c1ye.A04("messaging.montage.composer.fbhomebase.impl.MontageFbHomebaseLauncherImpl", "isFbHomebaseEnabledForChatHeadEntryPoint");
                            try {
                                try {
                                    zA1V = C18N.A1V(C1DO.A0A, C1CO.A08(), 36314781711803179L);
                                    C18P.A18(c1ye);
                                    return zA1V;
                                } catch (Exception e2) {
                                    throw e2;
                                }
                            } finally {
                            }
                        }
                        return false;
                    case 31:
                        A09(c7xxA00);
                        JTD jtd3 = c7xxA00.A00.A00;
                        AtomicInteger atomicIntegerA153 = C18N.A15();
                        c1ye = jtd3.A03;
                        c1ye.A05("messaging.montage.composer.fbhomebase.MontageFbHomebaseLauncherSpec", "isFbHomebaseEnabledForEndCardEntryPoint");
                        if (JTD.A00(jtd3)) {
                            atomicIntegerA153.getAndIncrement();
                            c1ye.A04("messaging.montage.composer.fbhomebase.impl.MontageFbHomebaseLauncherImpl", "isFbHomebaseEnabledForEndCardEntryPoint");
                            try {
                                try {
                                    zA1V = C18N.A1V(C1DO.A0A, C1CO.A08(), 36314781711737642L);
                                    return zA1V;
                                } catch (Exception e3) {
                                    throw e3;
                                }
                            } finally {
                            }
                        }
                        return false;
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    case 34:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    case 36:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                        A09(c7xxA00);
                        return true;
                }
            } finally {
                c1ye.A00();
            }
        }
        return false;
    }
}
