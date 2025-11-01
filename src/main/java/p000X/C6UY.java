package p000X;

import android.net.Uri;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.audio.fetch.RequestIgnoredException;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableMap;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import org.apache.http.client.HttpResponseException;

/* renamed from: X.6UY */
/* loaded from: classes4.dex */
public final class C6UY implements CallerContextable {
    public static final String __redex_internal_original_name = "FetchAudioExecutor";
    public final C6UZ A02 = (C6UZ) C272118f.A01(131146);
    public final C134796Ub A03 = (C134796Ub) C272118f.A01(67196);
    public final C134806Uc A04 = (C134806Uc) C272118f.A01(67197);
    public final C79Y A00 = (C79Y) AbstractC272018e.A05(65780);
    public final C273418w A01 = C273318u.A00(131265);

    public static final Uri A00(FbUserSession fbUserSession, C6UY c6uy, C1521379v c1521379v) throws RequestIgnoredException {
        long j;
        Uri uriA04;
        C188628un c188628un;
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 131266);
        C0M4 c0m4 = c6uy.A01.A00;
        c0m4.get();
        Uri uri = c1521379v.A00;
        C24750yX.A0C(uri);
        L9W l9wA00 = L9X.A00(uri, fbUserSession);
        C6UZ c6uz = c6uy.A02;
        C114045Wp c114045Wp = (C114045Wp) ((L8R) c6uz).A01.BAh(l9wA00.A00());
        Uri uriFromFile = c114045Wp != null ? Uri.fromFile(c114045Wp.A00) : null;
        if (uriFromFile != null) {
            c188628un = (C188628un) c29931Lm.get();
        } else {
            SystemClock.uptimeMillis();
            c0m4.get();
            L9W l9wA002 = L9X.A00(uri, fbUserSession);
            if (c1521379v.A01) {
                ConcurrentMap concurrentMap = c6uz.A05;
                Number number = (Number) concurrentMap.get(l9wA002);
                boolean z = false;
                if (number != null) {
                    if (((L8R) c6uz).A03.now() < number.longValue()) {
                        C60212oG c60212oG = ((L8R) c6uz).A00;
                        if (C60212oG.A00(c60212oG)) {
                            c60212oG.A06("ignored_request_due_to_cache_failure", 1L);
                        }
                        z = true;
                    } else {
                        concurrentMap.remove(l9wA002, number);
                    }
                }
                if (z) {
                    throw new RequestIgnoredException("Fetching audio clip was failed recently. Waiting for retrying.");
                }
            }
            C02M.A05("Download audio", -1415234636);
            try {
                try {
                    C134796Ub c134796Ub = c6uy.A03;
                    C44863L9b c44863L9b = new C44863L9b(l9wA002, c6uy);
                    String string = uri.toString();
                    C24750yX.A0C(string);
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324264999146967L) && string.startsWith("/data/")) {
                        uriA04 = C0C4.A04(AbstractC10760Rg.A0Z("file://", string));
                        if (uriA04 == null) {
                            C24750yX.A0F(uriA04);
                        }
                    } else {
                        uriA04 = uri;
                    }
                    ImmutableMap immutableMap = C112425Or.A06;
                    Object objA02 = c134796Ub.A02(new C112425Or(uriA04, CallerContext.A09(c134796Ub.getClass(), "audio_download"), c44863L9b));
                    C24750yX.A0C(objA02);
                    uriFromFile = (Uri) objA02;
                    C02M.A00(-766037299);
                    c188628un = (C188628un) c29931Lm.get();
                    C24750yX.A0G(uriFromFile, 1);
                } catch (HttpResponseException e) {
                    e = e;
                    j = 3600000;
                    AnonymousClass001.A1B(l9wA002, ((L8R) c6uz).A03.now() + j, c6uz.A05);
                    throw e;
                } catch (IOException e2) {
                    e = e2;
                    j = 20000;
                    AnonymousClass001.A1B(l9wA002, ((L8R) c6uz).A03.now() + j, c6uz.A05);
                    throw e;
                }
            } catch (Throwable th) {
                C02M.A00(-1131937296);
                throw th;
            }
        }
        c188628un.A00.Cju(uri, uriFromFile);
        return uriFromFile;
    }

    public final C1E4 A01(FbUserSession fbUserSession, C1521379v c1521379v) {
        C1E4 c1e4;
        C24750yX.A0G(fbUserSession, 0);
        this.A01.A00.get();
        Uri uri = c1521379v.A00;
        C24750yX.A0C(uri);
        L9W l9wA00 = L9X.A00(uri, fbUserSession);
        C134806Uc c134806Uc = this.A04;
        ConcurrentMap concurrentMap = c134806Uc.A03;
        L9Z l9z = (L9Z) concurrentMap.get(l9wA00);
        if (l9z != null) {
            C1E4 c1e42 = l9z.A00;
            if (!c1e42.isCancelled()) {
                return c1e42;
            }
            if (!c1e42.isCancelled()) {
                c1e42.cancel(false);
            }
        }
        CallableC188238tw callableC188238tw = new CallableC188238tw(0, c1521379v, this, fbUserSession);
        double dAbs = Math.abs(l9wA00.A00.hashCode() % 3);
        StringBuilder sbA0n = AnonymousClass001.A0n("audio-message-");
        sbA0n.append(dAbs);
        String string = sbA0n.toString();
        String string2 = uri.toString();
        C24750yX.A0C(string2);
        synchronized (c134806Uc) {
            C24750yX.A0G(string, 0);
            Map map = c134806Uc.A02;
            C1521479w c1521479w = (C1521479w) map.get(string);
            if (c1521479w == null) {
                c1521479w = new C1521479w(string);
                map.put(string, c1521479w);
            }
            if (concurrentMap.containsKey(l9wA00)) {
                C18960nH.A03(C134806Uc.class, AnonymousClass001.A0Z(l9wA00, "Already contains a callable for key ", AnonymousClass001.A0k()));
            }
            L9Z l9z2 = new L9Z(c134806Uc.A00, string, l9wA00, string2, callableC188238tw);
            concurrentMap.put(l9wA00, l9z2);
            c1521479w.A02.add(l9z2);
            C134806Uc.A00(c1521479w, c134806Uc);
            c1e4 = l9z2.A00;
        }
        return c1e4;
    }
}
