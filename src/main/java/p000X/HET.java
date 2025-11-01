package p000X;

import android.content.ContentProviderClient;
import android.database.Cursor;
import android.net.Uri;
import android.os.DeadObjectException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.fblibraries.fblogin.SsoSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HET implements Runnable {
    public static final String __redex_internal_original_name = "BaseAppUserStatusUtils$StatusFetchRunnable";
    public final FbUserSession A00;
    public final G0M A01;
    public final String A02;
    public final /* synthetic */ GQM A03;

    public HET(FbUserSession fbUserSession, G0M g0m, GQM gqm, String str) {
        C24750yX.A0G(fbUserSession, 2);
        this.A03 = gqm;
        this.A00 = fbUserSession;
        this.A02 = str;
        this.A01 = g0m;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097 A[PHI: r9 r10 r12 r13
      0x0097: PHI (r9v8 boolean) = (r9v5 boolean), (r9v9 boolean) binds: [B:40:0x00fe, B:20:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r10v11 boolean) = (r10v8 boolean), (r10v12 boolean) binds: [B:40:0x00fe, B:20:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r12v10 boolean) = (r12v7 boolean), (r12v11 boolean) binds: [B:40:0x00fe, B:20:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x0097: PHI (r13v10 boolean) = (r13v7 boolean), (r13v11 boolean) binds: [B:40:0x00fe, B:20:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea A[PHI: r8 r9 r10 r12 r13
      0x00ea: PHI (r8v8 com.facebook.common.util.TriState) = (r8v11 com.facebook.common.util.TriState), (r8v7 com.facebook.common.util.TriState) binds: [B:26:0x00a3, B:20:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r9v6 boolean) = (r9v8 boolean), (r9v9 boolean) binds: [B:26:0x00a3, B:20:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r10v9 boolean) = (r10v11 boolean), (r10v12 boolean) binds: [B:26:0x00a3, B:20:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r12v8 boolean) = (r12v10 boolean), (r12v11 boolean) binds: [B:26:0x00a3, B:20:0x0095] A[DONT_GENERATE, DONT_INLINE]
      0x00ea: PHI (r13v8 boolean) = (r13v10 boolean), (r13v11 boolean) binds: [B:26:0x00a3, B:20:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x020f A[Catch: Exception -> 0x0240, DeadObjectException -> 0x0244, SecurityException -> 0x0247, all -> 0x02ad, TryCatch #6 {DeadObjectException -> 0x0244, SecurityException -> 0x0247, Exception -> 0x0240, all -> 0x02ad, blocks: (B:51:0x016e, B:95:0x0231, B:96:0x0234, B:91:0x020b, B:92:0x020e, B:94:0x021c, B:93:0x020f), top: B:135:0x016a }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x023b  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        boolean zEquals;
        TriState triState;
        C34226GDj c34226GDj;
        C2L6 c2l6A0v;
        Uri uriA04;
        ContentProviderClient contentProviderClientA03;
        boolean z;
        boolean zA1T;
        boolean zA1T2;
        boolean zA1T3;
        boolean zA1T4;
        boolean zA1T5;
        boolean zA1T6;
        Map map;
        boolean z2;
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean z3;
        String str = this.A02;
        if (str == null) {
            return;
        }
        GQM gqm = this.A03;
        GQM gqm2 = this.A01.A01;
        long jNow = gqm2.A09.now();
        Boolean bool = gqm2.A03;
        if (bool == null || jNow - gqm2.A01 >= 60000) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(new SsoSource(1, AnonymousClass000.A00(14)));
            ArrayList arrayListA03 = C56X.A03(gqm2.A07.getApplicationContext(), arrayListA0t);
            if (!arrayListA03.isEmpty() && arrayListA03.get(0) != null) {
                FirstPartySsoSessionInfo firstPartySsoSessionInfo = (FirstPartySsoSessionInfo) arrayListA03.get(0);
                gqm2.A01 = jNow;
                zEquals = "2".equals(firstPartySsoSessionInfo.A00("user_status_info_version"));
                gqm2.A03 = Boolean.valueOf(zEquals);
            }
            triState = TriState.UNSET;
            ContentProviderClient contentProviderClient = null;
            try {
                try {
                    c2l6A0v = AbstractC93734aB.A0v();
                    c2l6A0v.A0r("userId", str);
                    uriA04 = C0C4.A04("content://com.facebook.orca.notify.MessengerLoggedInUserProvider/logged_in_user");
                    contentProviderClientA03 = AbstractC061404v.A02(Collections.singleton(AbstractC061304u.A0j)).A03(gqm.A06, uriA04);
                    try {
                    } catch (DeadObjectException unused) {
                        contentProviderClient = contentProviderClientA03;
                        C34397GPi.A00((C34397GPi) C273418w.A0D(gqm.A0B), "dead_object_exception");
                        c34226GDj = GQM.A0G;
                        if (contentProviderClient != null) {
                            contentProviderClient.release();
                        }
                        map = gqm.A0D;
                        synchronized (map) {
                        }
                    } catch (SecurityException unused2) {
                        contentProviderClient = contentProviderClientA03;
                        C34397GPi.A00((C34397GPi) C273418w.A0D(gqm.A0B), "security_exception");
                        c34226GDj = GQM.A0G;
                        if (contentProviderClient != null) {
                        }
                        map = gqm.A0D;
                        synchronized (map) {
                        }
                    } catch (Exception e) {
                        e = e;
                        contentProviderClient = contentProviderClientA03;
                        gqm.A08.softReport("BASE_APP_USER_STATUS_PROVIDER", "Exception in BaseAppUserStatusDelegate", e);
                        C34397GPi.A00((C34397GPi) C273418w.A0D(gqm.A0B), AbstractC44809L6o.A00(495));
                        c34226GDj = GQM.A0G;
                        if (contentProviderClient != null) {
                        }
                        map = gqm.A0D;
                        synchronized (map) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        contentProviderClient = contentProviderClientA03;
                        if (contentProviderClient != null) {
                            contentProviderClient.release();
                        }
                        throw th;
                    }
                } catch (DeadObjectException unused3) {
                } catch (SecurityException unused4) {
                } catch (Exception e2) {
                    e = e2;
                }
                if (contentProviderClientA03 == null) {
                    if (uriA04 != null) {
                        Cursor cursorQuery = contentProviderClientA03.query(uriA04, null, c2l6A0v.toString(), null, null);
                        z = false;
                        if (cursorQuery != null) {
                            zA1T = false;
                            zA1T2 = false;
                            zA1T3 = false;
                            zA1T4 = false;
                            zA1T5 = false;
                            zA1T6 = false;
                            while (true) {
                                try {
                                    if (!cursorQuery.moveToNext()) {
                                        break;
                                    }
                                    boolean zA1T7 = C18O.A1T(cursorQuery.getInt(0));
                                    if (cursorQuery.getColumnCount() >= 8) {
                                        zA1T6 = C18O.A1T(cursorQuery.getInt(7));
                                    }
                                    if (cursorQuery.getColumnCount() >= 7) {
                                        zA1T5 = C18O.A1T(cursorQuery.getInt(6));
                                    }
                                    if (cursorQuery.getColumnCount() >= 6) {
                                        zA1T4 = C18O.A1T(cursorQuery.getInt(5));
                                    }
                                    if (cursorQuery.getColumnCount() >= 5) {
                                        zA1T3 = C18O.A1T(cursorQuery.getInt(4));
                                    }
                                    if (zA1T7) {
                                        z = true;
                                        zA1T = true;
                                        break;
                                    }
                                    if (cursorQuery.getColumnCount() >= 2) {
                                        zA1T = C18O.A1T(cursorQuery.getInt(1));
                                    }
                                    if (cursorQuery.getColumnCount() >= 3) {
                                        triState = cursorQuery.getInt(2) > 0 ? TriState.YES : TriState.NO;
                                    }
                                    if (cursorQuery.getColumnCount() >= 4) {
                                        zA1T2 = C18O.A1T(cursorQuery.getInt(3));
                                    }
                                } finally {
                                    cursorQuery.close();
                                }
                            }
                        }
                        c34226GDj = new C34226GDj(triState, z, zA1T, zA1T2, zA1T3, zA1T4, zA1T5, zA1T6);
                        if (contentProviderClientA03 != null) {
                            contentProviderClientA03.release();
                        }
                    }
                    map = gqm.A0D;
                    synchronized (map) {
                        long jNow2 = gqm.A09.now();
                        FU5 fu5 = new FU5();
                        fu5.A01 = c34226GDj;
                        fu5.A00 = jNow2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        map.put(str, fu5);
                    }
                    Map map2 = gqm.A0E;
                    synchronized (map2) {
                        map2.remove(str);
                    }
                    return;
                }
                C34397GPi.A00((C34397GPi) C273418w.A0D(gqm.A0B), "no_provider_client");
                C34397GPi.A00((C34397GPi) C273418w.A0D(gqm.A0B), "no_cursor");
                z = false;
                zA1T = false;
                zA1T2 = false;
                zA1T3 = false;
                zA1T4 = false;
                zA1T5 = false;
                zA1T6 = false;
                c34226GDj = new C34226GDj(triState, z, zA1T, zA1T2, zA1T3, zA1T4, zA1T5, zA1T6);
                if (contentProviderClientA03 != null) {
                }
                map = gqm.A0D;
                synchronized (map) {
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            zEquals = bool.booleanValue();
        }
        if (zEquals) {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            arrayListA0t2.add(new SsoSource(1, AnonymousClass000.A00(14)));
            ArrayList arrayListA032 = C56X.A03(gqm2.A07.getApplicationContext(), arrayListA0t2);
            if (arrayListA032.isEmpty() || arrayListA032.get(0) == null) {
                triState = TriState.UNSET;
                ContentProviderClient contentProviderClient2 = null;
                c2l6A0v = AbstractC93734aB.A0v();
                c2l6A0v.A0r("userId", str);
                uriA04 = C0C4.A04("content://com.facebook.orca.notify.MessengerLoggedInUserProvider/logged_in_user");
                contentProviderClientA03 = AbstractC061404v.A02(Collections.singleton(AbstractC061304u.A0j)).A03(gqm.A06, uriA04);
                if (contentProviderClientA03 == null) {
                }
                C34397GPi.A00((C34397GPi) C273418w.A0D(gqm.A0B), "no_cursor");
                z = false;
                zA1T = false;
                zA1T2 = false;
                zA1T3 = false;
                zA1T4 = false;
                zA1T5 = false;
                zA1T6 = false;
                c34226GDj = new C34226GDj(triState, z, zA1T, zA1T2, zA1T3, zA1T4, zA1T5, zA1T6);
                if (contentProviderClientA03 != null) {
                }
            } else {
                FirstPartySsoSessionInfo firstPartySsoSessionInfo2 = (FirstPartySsoSessionInfo) arrayListA032.get(0);
                TriState triState2 = TriState.UNSET;
                String str2 = firstPartySsoSessionInfo2.A08;
                String strA00 = firstPartySsoSessionInfo2.A00(AbstractC93724aA.A00(1234));
                String strA002 = firstPartySsoSessionInfo2.A00(AbstractC93724aA.A00(1257));
                if ("2".equals(firstPartySsoSessionInfo2.A00("user_status_info_version"))) {
                    if (str.equals(str2)) {
                        zBooleanValue2 = Boolean.valueOf(strA00).booleanValue();
                        zBooleanValue = Boolean.valueOf(strA002).booleanValue();
                        z2 = true;
                    } else {
                        z2 = false;
                        zBooleanValue = false;
                        zBooleanValue2 = false;
                        z3 = false;
                        if (!str.equals(firstPartySsoSessionInfo2.A00(AbstractC93724aA.A00(1514)))) {
                            triState2 = (str2 == null || str2.equals(str)) ? TriState.NO : TriState.YES;
                            boolean zBooleanValue3 = triState2 == TriState.YES ? Boolean.valueOf(firstPartySsoSessionInfo2.A00(AbstractC93724aA.A00(1230))).booleanValue() : false;
                            if (!str.equals(firstPartySsoSessionInfo2.A00(AbstractC93724aA.A00(931)))) {
                                boolean z4 = z2;
                                c34226GDj = new C34226GDj(triState2, z2, z3, zBooleanValue3, zBooleanValue, zBooleanValue2, z4, Boolean.valueOf(firstPartySsoSessionInfo2.A00(AnonymousClass000.A00(242))).booleanValue());
                            }
                        }
                    }
                    z3 = true;
                    if (!z2) {
                    }
                }
            }
        }
        map = gqm.A0D;
        synchronized (map) {
        }
    }
}
