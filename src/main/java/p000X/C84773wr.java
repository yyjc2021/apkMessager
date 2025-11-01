package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.messaging.games.interfaces.GamesStartConfig;
import com.facebook.messaging.games.plugins.launcher.mobile.impl.GameLauncherImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.quicksilver.QuicksilverActivity;
import com.facebook.systrace.Systrace;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.3wr */
/* loaded from: classes3.dex */
public final class C84773wr implements HRU {
    public Context A00;
    public C0M4 A01;
    public C1Ae A02;

    /* JADX WARN: Removed duplicated region for block: B:266:0x01c8 A[Catch: Exception -> 0x022c, all -> 0x022e, TryCatch #6 {all -> 0x022e, blocks: (B:219:0x0120, B:221:0x0126, B:223:0x0134, B:224:0x0138, B:225:0x0139, B:227:0x0145, B:236:0x015d, B:237:0x0162, B:239:0x016d, B:240:0x0172, B:242:0x0176, B:243:0x017b, B:245:0x017f, B:246:0x0184, B:248:0x0188, B:249:0x018d, B:251:0x0191, B:252:0x0196, B:254:0x019a, B:255:0x019f, B:257:0x01a7, B:259:0x01ab, B:263:0x01bf, B:264:0x01c1, B:266:0x01c8, B:267:0x01cd, B:269:0x01dc, B:270:0x01e1, B:272:0x01e5, B:273:0x01ef, B:275:0x01f3, B:276:0x01f8, B:278:0x01fe, B:279:0x0203, B:281:0x0207, B:283:0x020d, B:285:0x0215, B:286:0x0219, B:262:0x01bc, B:229:0x014b, B:231:0x014f, B:234:0x0156, B:289:0x022d), top: B:310:0x0118, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x01dc A[Catch: Exception -> 0x022c, all -> 0x022e, TryCatch #6 {all -> 0x022e, blocks: (B:219:0x0120, B:221:0x0126, B:223:0x0134, B:224:0x0138, B:225:0x0139, B:227:0x0145, B:236:0x015d, B:237:0x0162, B:239:0x016d, B:240:0x0172, B:242:0x0176, B:243:0x017b, B:245:0x017f, B:246:0x0184, B:248:0x0188, B:249:0x018d, B:251:0x0191, B:252:0x0196, B:254:0x019a, B:255:0x019f, B:257:0x01a7, B:259:0x01ab, B:263:0x01bf, B:264:0x01c1, B:266:0x01c8, B:267:0x01cd, B:269:0x01dc, B:270:0x01e1, B:272:0x01e5, B:273:0x01ef, B:275:0x01f3, B:276:0x01f8, B:278:0x01fe, B:279:0x0203, B:281:0x0207, B:283:0x020d, B:285:0x0215, B:286:0x0219, B:262:0x01bc, B:229:0x014b, B:231:0x014f, B:234:0x0156, B:289:0x022d), top: B:310:0x0118, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x01e5 A[Catch: Exception -> 0x022c, all -> 0x022e, TryCatch #6 {all -> 0x022e, blocks: (B:219:0x0120, B:221:0x0126, B:223:0x0134, B:224:0x0138, B:225:0x0139, B:227:0x0145, B:236:0x015d, B:237:0x0162, B:239:0x016d, B:240:0x0172, B:242:0x0176, B:243:0x017b, B:245:0x017f, B:246:0x0184, B:248:0x0188, B:249:0x018d, B:251:0x0191, B:252:0x0196, B:254:0x019a, B:255:0x019f, B:257:0x01a7, B:259:0x01ab, B:263:0x01bf, B:264:0x01c1, B:266:0x01c8, B:267:0x01cd, B:269:0x01dc, B:270:0x01e1, B:272:0x01e5, B:273:0x01ef, B:275:0x01f3, B:276:0x01f8, B:278:0x01fe, B:279:0x0203, B:281:0x0207, B:283:0x020d, B:285:0x0215, B:286:0x0219, B:262:0x01bc, B:229:0x014b, B:231:0x014f, B:234:0x0156, B:289:0x022d), top: B:310:0x0118, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x01f3 A[Catch: Exception -> 0x022c, all -> 0x022e, TryCatch #6 {all -> 0x022e, blocks: (B:219:0x0120, B:221:0x0126, B:223:0x0134, B:224:0x0138, B:225:0x0139, B:227:0x0145, B:236:0x015d, B:237:0x0162, B:239:0x016d, B:240:0x0172, B:242:0x0176, B:243:0x017b, B:245:0x017f, B:246:0x0184, B:248:0x0188, B:249:0x018d, B:251:0x0191, B:252:0x0196, B:254:0x019a, B:255:0x019f, B:257:0x01a7, B:259:0x01ab, B:263:0x01bf, B:264:0x01c1, B:266:0x01c8, B:267:0x01cd, B:269:0x01dc, B:270:0x01e1, B:272:0x01e5, B:273:0x01ef, B:275:0x01f3, B:276:0x01f8, B:278:0x01fe, B:279:0x0203, B:281:0x0207, B:283:0x020d, B:285:0x0215, B:286:0x0219, B:262:0x01bc, B:229:0x014b, B:231:0x014f, B:234:0x0156, B:289:0x022d), top: B:310:0x0118, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x01fe A[Catch: Exception -> 0x022c, all -> 0x022e, TryCatch #6 {all -> 0x022e, blocks: (B:219:0x0120, B:221:0x0126, B:223:0x0134, B:224:0x0138, B:225:0x0139, B:227:0x0145, B:236:0x015d, B:237:0x0162, B:239:0x016d, B:240:0x0172, B:242:0x0176, B:243:0x017b, B:245:0x017f, B:246:0x0184, B:248:0x0188, B:249:0x018d, B:251:0x0191, B:252:0x0196, B:254:0x019a, B:255:0x019f, B:257:0x01a7, B:259:0x01ab, B:263:0x01bf, B:264:0x01c1, B:266:0x01c8, B:267:0x01cd, B:269:0x01dc, B:270:0x01e1, B:272:0x01e5, B:273:0x01ef, B:275:0x01f3, B:276:0x01f8, B:278:0x01fe, B:279:0x0203, B:281:0x0207, B:283:0x020d, B:285:0x0215, B:286:0x0219, B:262:0x01bc, B:229:0x014b, B:231:0x014f, B:234:0x0156, B:289:0x022d), top: B:310:0x0118, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0219 A[Catch: Exception -> 0x022c, all -> 0x022e, TRY_LEAVE, TryCatch #6 {all -> 0x022e, blocks: (B:219:0x0120, B:221:0x0126, B:223:0x0134, B:224:0x0138, B:225:0x0139, B:227:0x0145, B:236:0x015d, B:237:0x0162, B:239:0x016d, B:240:0x0172, B:242:0x0176, B:243:0x017b, B:245:0x017f, B:246:0x0184, B:248:0x0188, B:249:0x018d, B:251:0x0191, B:252:0x0196, B:254:0x019a, B:255:0x019f, B:257:0x01a7, B:259:0x01ab, B:263:0x01bf, B:264:0x01c1, B:266:0x01c8, B:267:0x01cd, B:269:0x01dc, B:270:0x01e1, B:272:0x01e5, B:273:0x01ef, B:275:0x01f3, B:276:0x01f8, B:278:0x01fe, B:279:0x0203, B:281:0x0207, B:283:0x020d, B:285:0x0215, B:286:0x0219, B:262:0x01bc, B:229:0x014b, B:231:0x014f, B:234:0x0156, B:289:0x022d), top: B:310:0x0118, outer: #1, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0118 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.HRU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void DCE(Context context, GamesStartConfig gamesStartConfig) {
        String str;
        long j;
        int i;
        String str2;
        MJ1 mj1;
        String str3;
        String str4;
        ImmutableList immutableList;
        String str5;
        C52V c52v;
        String str6;
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        C24750yX.A0G(context, 0);
        String str7 = gamesStartConfig.A0E;
        if (str7 == null || str7.length() == 0) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (C24750yX.areEqual(str7, AbstractC47194Me2.A00(C0RG.A0S))) {
            C273418w.A06(((C208969wT) this.A01.get()).A01).DBH(new C09D(C09D.A01("messenger_games", "Unknown games entry point")));
        }
        String str8 = gamesStartConfig.A0C;
        if ((str8 == null || str8.length() == 0) && ((str = gamesStartConfig.A0D) == null || str.length() == 0)) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        String string = null;
        C92374To c92374To = (C92374To) C1Y5.A00("com_facebook_messaging_games_plugins_interfaces_launcher_GameLauncherInterfaceSpec", "All", new Object[]{C1BN.A08(AbstractC76803hP.A0G(context)), context});
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4T0 c4t0 = c92374To.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c4t0.A04;
        c1ye.A05("messaging.games.launcher.GameLauncherInterfaceSpec", "launch");
        try {
            if (c4t0.A05 != null) {
                if (c4t0.A05 != C1Y5.A03) {
                }
                return;
            }
            atomicIntegerA15.getAndIncrement();
            C1YE c1ye2 = c4t0.A04;
            c1ye2.A02("messaging.games.launcher.mobile.impl.GameLauncherImpl");
            try {
                try {
                    C4H2 c4h2 = c4t0.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.games.plugins.launcher.mobile.GamesLauncherMobileKillSwitch")) == null) {
                        int i2 = C1Y5.A00;
                        int i3 = C4SW.A00;
                        if (i3 != i2 || (bool = C4SW.A01) == null) {
                            if (C4SW.A01 == null || i3 != i2) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye2.A03("messaging.games.launcher.mobile.GamesLauncherMobileKillSwitch");
                                try {
                                    try {
                                        C4SW.A01 = true;
                                        C4SW.A00 = i2;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye2.A01();
                                }
                            }
                            zBooleanValue = C4SW.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c4t0.A01;
                        Context context2 = c4t0.A00;
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(context2, 2);
                        GameLauncherImpl gameLauncherImpl = new GameLauncherImpl();
                        gameLauncherImpl.A01 = fbUserSession;
                        gameLauncherImpl.A00 = context2;
                        gameLauncherImpl.A02 = C273518x.A00(3);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c4t0.A03 = gameLauncherImpl;
                        c4t0.A05 = C1Y5.A02;
                    } else {
                        c4t0.A05 = C1Y5.A03;
                    }
                    C18P.A17(c1ye2);
                    if (c4t0.A05 != C1Y5.A03) {
                        try {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.games.launcher.mobile.impl.GameLauncherImpl", "launch");
                            try {
                                GameLauncherImpl gameLauncherImpl2 = c4t0.A03;
                                ThreadKey threadKey = gamesStartConfig.A01;
                                if (threadKey != null && (string = Long.valueOf(threadKey.A0w()).toString()) == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                Context context3 = gameLauncherImpl2.A00;
                                Intent intentA0E = C18N.A0E(context3, QuicksilverActivity.class);
                                String str9 = gamesStartConfig.A0C;
                                if ((str9 == null || str9.length() == 0) && ((str2 = gamesStartConfig.A0D) == null || str2.length() == 0)) {
                                    throw AnonymousClass001.A0P("Check failed.");
                                }
                                if (str9 != null) {
                                    intentA0E.putExtra("app_id", str9);
                                }
                                intentA0E.putExtra(Property.SYMBOL_Z_ORDER_SOURCE, gamesStartConfig.A0E);
                                String str10 = gamesStartConfig.A08;
                                if (str10 != null) {
                                    intentA0E.putExtra("custom_update_id", str10);
                                }
                                String str11 = gamesStartConfig.A05;
                                if (str11 != null) {
                                    intentA0E.putExtra("content_identifer", str11);
                                }
                                String str12 = gamesStartConfig.A04;
                                if (str12 != null) {
                                    intentA0E.putExtra("click_identifer", str12);
                                }
                                String str13 = gamesStartConfig.A0A;
                                if (str13 != null) {
                                    intentA0E.putExtra("entrypoint_feature", str13);
                                }
                                String str14 = gamesStartConfig.A0B;
                                if (str14 != null) {
                                    intentA0E.putExtra("gd_impression_id", str14);
                                }
                                String str15 = gamesStartConfig.A0I;
                                if (str15 != null) {
                                    intentA0E.putExtra("play_style", str15);
                                }
                                String str16 = gamesStartConfig.A07;
                                if (str16 == null || (str6 = gamesStartConfig.A06) == null) {
                                    intentA0E.putExtra("source_id", string);
                                } else {
                                    intentA0E.putExtra("source_id", str6);
                                    MJ1 mj12 = MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                    mj1 = (MJ1) EnumHelper.A00(str16, mj12);
                                    C24750yX.A0C(mj1);
                                    if (mj1 == mj12) {
                                    }
                                    intentA0E.putExtra("source_context", mj1);
                                    str3 = gamesStartConfig.A0G;
                                    if (str3 != null) {
                                        intentA0E.putExtra("invitation_id", str3);
                                    }
                                    intentA0E.putExtra(AbstractC44809L6o.A00(549), gamesStartConfig.A0L);
                                    str4 = gamesStartConfig.A09;
                                    if (str4 != null) {
                                        intentA0E.putExtra("entry_point_data", str4);
                                    }
                                    immutableList = gamesStartConfig.A02;
                                    if (immutableList != null) {
                                        intentA0E.putStringArrayListExtra("required_permission_list", new ArrayList<>(immutableList));
                                    }
                                    str5 = gamesStartConfig.A0D;
                                    if (str5 != null) {
                                        intentA0E.putExtra("game_link", str5);
                                    }
                                    if (context3 == context3.getApplicationContext()) {
                                        intentA0E.setFlags(805306368);
                                    }
                                    c52v = gamesStartConfig.A00;
                                    if (c52v != null || c52v.get() == 0) {
                                        ((C06I) C273418w.A0D(gameLauncherImpl2.A02)).A06().A0B(context3, intentA0E);
                                    } else {
                                        InterfaceC93364Yw interfaceC93364Yw = (InterfaceC93364Yw) c52v.get();
                                        if (interfaceC93364Yw != null) {
                                            interfaceC93364Yw.Bd6(intentA0E);
                                        }
                                    }
                                    C18P.A18(c1ye);
                                }
                                mj1 = MJ1.THREAD;
                                intentA0E.putExtra("source_context", mj1);
                                str3 = gamesStartConfig.A0G;
                                if (str3 != null) {
                                }
                                intentA0E.putExtra(AbstractC44809L6o.A00(549), gamesStartConfig.A0L);
                                str4 = gamesStartConfig.A09;
                                if (str4 != null) {
                                }
                                immutableList = gamesStartConfig.A02;
                                if (immutableList != null) {
                                }
                                str5 = gamesStartConfig.A0D;
                                if (str5 != null) {
                                }
                                if (context3 == context3.getApplicationContext()) {
                                }
                                c52v = gamesStartConfig.A00;
                                if (c52v != null) {
                                    ((C06I) C273418w.A0D(gameLauncherImpl2.A02)).A06().A0B(context3, intentA0E);
                                    C18P.A18(c1ye);
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = 820237276;
                        }
                    }
                    return;
                } catch (Exception e3) {
                    c4t0.A05 = C1Y5.A03;
                    throw e3;
                }
            } catch (Throwable th2) {
                th = th2;
                j = c1ye2.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye.A00();
        }
    }
}
