package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.util.DisplayMetrics;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.2FT */
/* loaded from: classes2.dex */
public final class C2FT extends C4LA implements InterfaceC90284Je, C4J3 {
    public Optional A00 = Absent.INSTANCE;
    public boolean A01;
    public final long A02;
    public final Context A03;
    public final InterfaceC17960lN A04;
    public final InterfaceC90164Io A05;
    public final C2FS A06;
    public final LightweightQuickPerformanceLogger A07;
    public final C4Lm A08;
    public final C2FU A09;

    public C2FT(C4Lm c4Lm, C2FS c2fs) {
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) C272118f.A01(131128);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C2FU c2fu = (C2FU) C272118f.A01(147536);
        this.A08 = c4Lm;
        this.A06 = c2fs;
        this.A04 = interfaceC17960lN;
        this.A07 = lightweightQuickPerformanceLogger;
        this.A05 = interfaceC90164IoA08;
        this.A02 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxJ(36593894456297356L, 86400000L);
        this.A09 = c2fu;
        this.A03 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
    }

    @NeverInline
    private final synchronized void A00() {
        if (!this.A01) {
            this.A00 = this.A06.A00();
            this.A01 = true;
        }
    }

    private final void A01(Uri uri, Object obj, String str, String str2) {
        Object obj2;
        if (this.A00.isPresent() && C24750yX.areEqual(((C86223zt) this.A00.get()).A03, uri)) {
            long jA07 = AnonymousClass001.A07(((C86223zt) this.A00.get()).A04.mo10or((Object) (-1L)));
            C2FS c2fs = this.A06;
            Object obj3 = this.A00.get();
            C24750yX.A0C(obj3);
            C86223zt c86223zt = (C86223zt) obj3;
            if (jA07 > -1) {
                C24750yX.A0G(c86223zt, 0);
                FbSharedPreferences fbSharedPreferences = c2fs.A00;
                if (!C24750yX.areEqual(c86223zt.A03.toString(), fbSharedPreferences.BGH(c2fs.A0G))) {
                    throw AnonymousClass001.A0P("Check failed.");
                }
                C18O.A1H(fbSharedPreferences.edit(), c2fs.A0F, c86223zt.A01);
                obj2 = c2fs.A00().get();
                C24750yX.A0C(obj2);
            } else {
                long jNow = this.A04.now();
                C24750yX.A0F(Long.valueOf(jNow));
                String strA01 = C19510oB.A01();
                synchronized (c2fs) {
                    C24750yX.A0G(c86223zt, 0);
                    FbSharedPreferences fbSharedPreferences2 = c2fs.A00;
                    if (!C24750yX.areEqual(c86223zt.A03.toString(), fbSharedPreferences2.BGH(c2fs.A0G))) {
                        throw C18N.A0k();
                    }
                    C48c c48cEdit = fbSharedPreferences2.edit();
                    c48cEdit.CkB(c2fs.A0D, jNow);
                    c48cEdit.CkF(c2fs.A0A, str);
                    c48cEdit.CkF(c2fs.A0B, obj != null ? obj.toString() : null);
                    c48cEdit.CkF(c2fs.A0C, strA01);
                    c48cEdit.Ck8(c2fs.A0F, 0);
                    c48cEdit.CkF(c2fs.A09, str2);
                    c48cEdit.commit();
                    Object obj4 = c2fs.A00().get();
                    C24750yX.A0C(obj4);
                    obj2 = (C86223zt) obj4;
                }
            }
            this.A00 = Optional.fromNullable(obj2);
        }
    }

    @Override // p000X.C4LA
    public void A02(C111725Lp c111725Lp) {
        Uri uri;
        String strA0G;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
        ContextChain contextChain = null;
        Map map = c111725Lp.A0F;
        Object obj = map != null ? map.get("uri_source") : null;
        if (!(obj instanceof Uri) || (uri = (Uri) obj) == null) {
            uri = Uri.EMPTY;
        }
        Object obj2 = c111725Lp.A06;
        if (obj2 instanceof CallerContext) {
            CallerContext callerContext = (CallerContext) obj2;
            strA0G = callerContext.A0G();
            contextChain = callerContext.A01;
        } else {
            strA0G = "";
        }
        A01(uri, contextChain, strA0G, "controller-listener-2");
    }

    @Override // p000X.C4J3
    public synchronized void CH5(CallerContext callerContext, C2CD c2cd, int i, boolean z, boolean z2) {
        Resources resources;
        DisplayMetrics displayMetrics;
        String strValueOf;
        String string;
        C86223zt c86223zt;
        Object obj;
        C24750yX.A0G(c2cd, 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A05;
        if (mobileConfigUnsafeContext.Ac4(36312419479393439L)) {
            A00();
            if (!this.A00.isPresent() && this.A08.Cgb(c2cd)) {
                ContextChain contextChain = callerContext.A01;
                if (contextChain != null) {
                    Map map = contextChain.A01;
                    strValueOf = null;
                    if (map != null && (obj = map.get("feed_unit_id")) != null) {
                        strValueOf = String.valueOf(obj);
                    }
                } else {
                    strValueOf = null;
                }
                C2FS c2fs = this.A06;
                Uri uri = c2cd.A05;
                C24750yX.A0C(uri);
                long jNow = this.A04.now();
                String strA0G = callerContext.A0G();
                if (contextChain == null || (string = contextChain.toString()) == null) {
                    string = "";
                }
                String str = callerContext.A02;
                if (str == null) {
                    str = XplatRemoteAsset.UNKNOWN;
                }
                String strA01 = C19510oB.A01();
                String str2 = callerContext.A05;
                if (str2 == null) {
                    str2 = XplatRemoteAsset.UNKNOWN;
                }
                synchronized (c2fs) {
                    try {
                        C48c c48cEdit = c2fs.A00.edit();
                        c48cEdit.CkF(c2fs.A0G, uri.toString());
                        c48cEdit.Ck8(c2fs.A0F, 0);
                        c48cEdit.Ck8(c2fs.A01, i);
                        c48cEdit.CkB(c2fs.A08, jNow);
                        C48c c48cPutBoolean = c48cEdit.putBoolean(c2fs.A0E, z);
                        c48cPutBoolean.CkF(c2fs.A03, strA0G);
                        c48cPutBoolean.CkF(c2fs.A05, string);
                        c48cPutBoolean.CkF(c2fs.A02, str);
                        c48cPutBoolean.CkF(c2fs.A06, strA01);
                        c48cPutBoolean.CkF(c2fs.A07, str2);
                        c48cPutBoolean.CkF(c2fs.A04, strValueOf);
                        c48cPutBoolean.commit();
                        Object obj2 = c2fs.A00().get();
                        C24750yX.A0C(obj2);
                        c86223zt = (C86223zt) obj2;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.A00 = Optional.m407of(c86223zt);
            }
            if (mobileConfigUnsafeContext.Ac4(36312419479393439L)) {
                try {
                    if (this.A00.isPresent()) {
                        long jNow2 = this.A04.now() - ((C86223zt) this.A00.get()).A02;
                        if (jNow2 >= this.A02) {
                            Object obj3 = this.A00.get();
                            C2FS c2fs2 = this.A06;
                            synchronized (c2fs2) {
                                C48c c48cEdit2 = c2fs2.A00.edit();
                                c48cEdit2.Cph(c2fs2.A0H);
                                c48cEdit2.commit();
                            }
                            this.A00 = Absent.INSTANCE;
                            EventBuilder eventBuilderMarkEventBuilder = this.A07.markEventBuilder(46399489, "fetch_efficiency");
                            if (mobileConfigUnsafeContext.Ac4(36312419479524512L)) {
                                eventBuilderMarkEventBuilder.annotate(TraceFieldType.Uri, Math.abs(((C86223zt) obj3).A03.hashCode()));
                            }
                            C86223zt c86223zt2 = (C86223zt) obj3;
                            EventBuilder eventBuilderAnnotate = eventBuilderMarkEventBuilder.annotate("tracking_duration", jNow2).annotate("times_requested", c86223zt2.A01).annotate(TraceFieldType.ContentLength, c86223zt2.A00).annotate("fetch_time_ms", c86223zt2.A02).annotate("is_prefetch", c86223zt2.A0F).annotate("fetch_calling_class", c86223zt2.A06).annotate("fetch_context_chain", c86223zt2.A08).annotate("fetch_analytics_tag", c86223zt2.A05).annotate("fetch_module_analytics_tag", c86223zt2.A0A).annotate("fetch_endpoint", c86223zt2.A09);
                            Optional optional = c86223zt2.A04;
                            Long l = optional.isPresent() ? (Long) optional.get() : -1L;
                            C24750yX.A0F(l);
                            EventBuilder eventBuilderAnnotate2 = eventBuilderAnnotate.annotate("first_ui_time", l.longValue()).annotate("first_ui_calling_class", c86223zt2.A0C).annotate("first_ui_context_chain", c86223zt2.A0D).annotate("first_ui_endpoint", c86223zt2.A0E).annotate("first_ui_callback_source", c86223zt2.A0B);
                            String str3 = c86223zt2.A07;
                            if (str3 != null) {
                                eventBuilderAnnotate2.annotate("fetch_content_id", str3);
                            }
                            Context context = this.A03;
                            if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
                                eventBuilderMarkEventBuilder.annotate("screen_density", displayMetrics.densityDpi);
                                eventBuilderMarkEventBuilder.annotate("screen_width", displayMetrics.widthPixels);
                                eventBuilderMarkEventBuilder.annotate("screen_height", displayMetrics.heightPixels);
                            }
                            eventBuilderAnnotate2.report();
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // p000X.C4LA, p000X.AnonymousClass446
    public void CPt(C4Hb c4Hb) {
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C24750yX.A0G(C1BN.A06(interfaceC90234Iy), 0);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) this.A05;
        if (mobileConfigUnsafeContext.Ac4(36312419480048802L)) {
            return;
        }
        C46J c46j = (C46J) c4Hb;
        C2CD c2cd = c46j.A07;
        Object obj = c46j.A08;
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.common.callercontext.CallerContext");
        CallerContext callerContext = (CallerContext) obj;
        String strA0G = callerContext.A0G();
        String strValueOf = !"".equals(strA0G) ? String.valueOf(callerContext.A01) : "";
        boolean zBaC = c4Hb.BaC();
        c4Hb.AnW("", "origin");
        if (!mobileConfigUnsafeContext.Ac4(36312419479393439L) || zBaC) {
            return;
        }
        A00();
        A01(c2cd.A05, strValueOf, strA0G, "on-request-success");
    }
}
