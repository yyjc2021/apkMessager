package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.build.BuildConstants;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.google.common.base.Absent;
import com.google.common.base.Functions$ConstantFunction;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Present;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import redex.C$StoreFenceHelper;

/* renamed from: X.2dW */
/* loaded from: classes2.dex */
public final class C55252dW {
    public C35T A00;
    public CallableC55152dM A01;
    public Locale A02;
    public final C0M4 A03 = FbInjector.A00;
    public final C0M4 A06 = new C271818c(114790);
    public final C0M4 A04 = new C271818c(16422);
    public final C0M4 A05 = new C271818c(67028);

    private C1G3 A00(Locale locale) {
        Optional present;
        int i;
        C0M4 c0m4;
        File file;
        short s;
        short s2;
        C3L7 c3l7 = (C3L7) this.A06.get();
        Object obj = this.A03.get();
        String string = locale.toString();
        C24750yX.A0G(obj, 0);
        C02M.A05("QTStringResourcesProvider.get", -1740084590);
        try {
            FbUserSession fbUserSessionA08 = C1BN.A08(AbstractC272018e.A05(65552));
            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSessionA08;
            if (fbUserSessionImpl.A04) {
                C18960nH.A0F(C3L7.A05, "Failed to get logged-in user id");
                present = Absent.INSTANCE;
                C24750yX.A0C(present);
                i = 1471917713;
            } else {
                String str = fbUserSessionImpl.A00;
                present = Absent.INSTANCE;
                try {
                    c0m4 = c3l7.A04.A00;
                    C5JN c5jn = (C5JN) c0m4.get();
                    C24750yX.A0F(string);
                    C24750yX.A0G(string, 0);
                    C5JN.A02(c5jn, new C50304OKz(string, str), 4456456);
                    JOS jos = (JOS) C273418w.A0D(c3l7.A03);
                    C273418w.A0G(c3l7.A00);
                    try {
                        file = ((C5JO) C273418w.A0D(jos.A00)).A01(fbUserSessionA08, string, str, BuildConstants.A01()).A02;
                    } catch (Exception e) {
                        throw new C74433b9(e);
                    }
                } catch (Exception e2) {
                    C5JN c5jn2 = (C5JN) C273418w.A0D(c3l7.A04);
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                    C5JN.A01(c5jn2, e2, 4456456);
                }
                if (file == null) {
                    Preconditions.checkNotNull(file);
                    throw C0RU.createAndThrow();
                }
                byte[] bArrA00 = C101564oY.A00(file);
                if (bArrA00 == null) {
                    throw AnonymousClass001.A0O();
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArrA00);
                C679737y c679737y = new C679737y();
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                c679737y.A00 = byteBufferWrap.getInt(byteBufferWrap.position()) + byteBufferWrap.position();
                c679737y.A01 = byteBufferWrap;
                C68593Bo c68593Bo = new C68593Bo();
                c68593Bo.A01 = c679737y;
                c68593Bo.A04 = AnonymousClass001.A0w();
                c68593Bo.A02 = AnonymousClass001.A0w();
                c68593Bo.A03 = AnonymousClass001.A0w();
                c68593Bo.A00 = AbstractC55232dU.A00(string);
                int iA08 = c679737y.A08(6);
                int iA0A = iA08 != 0 ? c679737y.A0A(iA08) : 0;
                for (int i2 = 0; i2 < iA0A; i2++) {
                    Integer numValueOf = Integer.valueOf(i2);
                    Map map = c68593Bo.A04;
                    ByteBuffer byteBuffer = null;
                    int iA01 = 0;
                    int iA082 = c679737y.A08(6);
                    if (iA082 != 0) {
                        iA01 = C18P.A01(c679737y, iA082, i2);
                        byteBuffer = c679737y.A01;
                    }
                    int iA09 = C18N.A09(byteBuffer, iA01);
                    C18N.A1M(numValueOf, map, (4 >= byteBuffer.getShort(iA09) || (s2 = byteBuffer.getShort(iA09 + 4)) == 0) ? 0 : byteBuffer.getInt(s2 + iA01));
                }
                int iA04 = c679737y.A04();
                if (iA04 != 0) {
                    int iA0A2 = c679737y.A0A(iA04);
                    for (int i3 = 0; i3 < iA0A2; i3++) {
                        Integer numValueOf2 = Integer.valueOf(i3);
                        Map map2 = c68593Bo.A02;
                        ByteBuffer byteBuffer2 = null;
                        int iA012 = 0;
                        int iA042 = c679737y.A04();
                        if (iA042 != 0) {
                            iA012 = C18P.A01(c679737y, iA042, i3);
                            byteBuffer2 = c679737y.A01;
                        }
                        int iA092 = C18N.A09(byteBuffer2, iA012);
                        C18N.A1M(numValueOf2, map2, (4 >= byteBuffer2.getShort(iA092) || (s = byteBuffer2.getShort(iA092 + 4)) == 0) ? 0 : byteBuffer2.getInt(s + iA012));
                    }
                }
                int iA07 = c679737y.A07();
                if (iA07 != 0) {
                    int iA0A3 = c679737y.A0A(iA07);
                    for (int i4 = 0; i4 < iA0A3; i4++) {
                        Integer numValueOf3 = Integer.valueOf(i4);
                        Map map3 = c68593Bo.A03;
                        int iA072 = c679737y.A07();
                        map3.put(iA072 != 0 ? c679737y.A0B(c679737y.A09(iA072) + (i4 * 4)) : null, numValueOf3);
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C273418w.A0G(c3l7.A02);
                InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C273418w.A0D(c3l7.A01);
                C24750yX.A0G(interfaceC17960lN, 2);
                C3IU c3iu = new C3IU();
                c3iu.A04 = str;
                c3iu.A00 = interfaceC17960lN;
                c3iu.A01 = ((C056302e) C271818c.A00(66309).get()).A00(AbstractC10760Rg.A0Z("qt_exposure_log_user_prefs_", str));
                c3iu.A02 = C273518x.A00(65728);
                c3iu.A03 = C273518x.A00(16518);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C74243an c74243an = new InterfaceC12750aj() { // from class: X.3an
                    @Override // p000X.InterfaceC12750aj
                    public /* bridge */ /* synthetic */ Object get() {
                        return ((FbUserSessionImpl) C18P.A0K()).A00;
                    }
                };
                C24750yX.A0G(c74243an, 4);
                C35U c35u = new C35U();
                c35u.A01 = c68593Bo;
                c35u.A00 = c3iu;
                c35u.A02 = str;
                c35u.A03 = c74243an;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                present = new Present(c35u);
                C5JN c5jn3 = (C5JN) c0m4.get();
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                ((LightweightQuickPerformanceLogger) C273418w.A0D(c5jn3.A00)).markerEnd(4456456, (short) 2);
                C24750yX.A0F(present);
                i = -944213348;
            }
            C02M.A00(i);
            if (present.isPresent()) {
                return (C1G3) present.get();
            }
            return null;
        } catch (Throwable th) {
            C02M.A00(508422866);
            throw th;
        }
    }

    public static void A01(C55252dW c55252dW, Callable callable) {
        C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
        c1i7.A05 = callable;
        ListenableFuture listenableFutureA03 = ((C1IT) c55252dW.A05.get()).A03(C1I7.A00(c1i7, "LoadOptionalLanguagePack"), "None");
        Functions$ConstantFunction functions$ConstantFunction = new Functions$ConstantFunction();
        functions$ConstantFunction.value = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2AA.A02(functions$ConstantFunction, listenableFutureA03, C26G.A01);
    }

    public void A02() {
        Locale locale;
        if (this.A00 == null || (locale = this.A02) == null) {
            return;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C1G3 c1g3A00 = A00(locale);
        if (c1g3A00 != null) {
            arrayListA0t.add(c1g3A00);
        }
        try {
            CallableC55152dM callableC55152dM = this.A01;
            Preconditions.checkNotNull(callableC55152dM);
            try {
                callableC55152dM.A04.A00.get();
            } catch (Throwable th) {
                C18960nH.A0I("i18n_LanguagePackLoader", "No available fbt delta language pack.", th);
            }
        } catch (IOException unused) {
        }
        if (arrayListA0t.isEmpty()) {
            return;
        }
        C35T c35t = this.A00;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
        immutableListCopyOf.size();
        c35t.A00 = immutableListCopyOf;
    }
}
