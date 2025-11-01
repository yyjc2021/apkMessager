package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.keyboardls.avatartab.plugins.core.tabs.AvatarTabImplementation;
import com.facebook.stickers.keyboardls.favoritesttab.plugins.plugins.core.tabs.FavoritesTabImplementation;
import com.facebook.stickers.keyboardls.generatedtab.plugins.core.tabs.GeneratedTabImplementation;
import com.facebook.stickers.keyboardls.recenttab.plugins.core.tabs.RecentTabImplementation;
import com.facebook.stickers.keyboardls.stickerpacktab.plugins.core.tabs.StickerPackTabsImplementation;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.TUz, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58573TUz {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public C1YE A04;
    public AvatarTabImplementation A05;
    public FavoritesTabImplementation A06;
    public GeneratedTabImplementation A07;
    public InterfaceC44608KzS A08;
    public RecentTabImplementation A09;
    public StickerPackTabsImplementation A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    public static int A00(C58573TUz c58573TUz) {
        int i = c58573TUz.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A05(c58573TUz) ? 1 : 0);
            int i3 = A1N;
            if (A04(c58573TUz)) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A03(c58573TUz)) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A02(c58573TUz)) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A01(c58573TUz)) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A06(c58573TUz)) {
                i7 = i6 + 1;
            }
            c58573TUz.A00 = i7;
            i2 = i7;
        }
        return i2;
    }

    public static boolean A01(C58573TUz c58573TUz) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c58573TUz.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58573TUz.A04;
            c1ye.A02("stickers.keyboardls.avatartab.core.tabs.AvatarTabImplementation");
            try {
                try {
                    C4H2 c4h2 = c58573TUz.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.stickers.keyboardls.avatartab.plugins.core.KeyboardlsAvatartabCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57087Sde.A00;
                        if (i2 != i || (bool = AbstractC57087Sde.A01) == null) {
                            if (AbstractC57087Sde.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("stickers.keyboardls.avatartab.core.KeyboardlsAvatartabCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC57087Sde.A01 = C18P.A0b(C1CO.A08(), 36317483247874648L);
                                        AbstractC57087Sde.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57087Sde.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = c58573TUz.A01;
                        InterfaceC44608KzS interfaceC44608KzS = c58573TUz.A08;
                        FbUserSession fbUserSession = c58573TUz.A02;
                        AbstractC93764aE.A0j(1, context, interfaceC44608KzS, fbUserSession);
                        AvatarTabImplementation avatarTabImplementation = new AvatarTabImplementation();
                        avatarTabImplementation.A00 = context;
                        avatarTabImplementation.A03 = interfaceC44608KzS;
                        avatarTabImplementation.A01 = fbUserSession;
                        avatarTabImplementation.A02 = C273318u.A00(148121);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58573TUz.A05 = avatarTabImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c58573TUz.A0B = obj;
                } catch (Exception e2) {
                    c58573TUz.A0B = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58573TUz.A0B != C1Y5.A03;
    }

    public static boolean A02(C58573TUz c58573TUz) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c58573TUz.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58573TUz.A04;
            c1ye.A02("stickers.keyboardls.favoritesttab.plugins.core.tabs.FavoritesTabImplementation");
            try {
                try {
                    C4H2 c4h2 = c58573TUz.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.stickers.keyboardls.favoritesttab.plugins.plugins.core.KeyboardlsFavoritesttabCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57088Sdf.A00;
                        if (i2 != i || (bool = AbstractC57088Sdf.A01) == null) {
                            if (AbstractC57088Sdf.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("stickers.keyboardls.favoritesttab.plugins.core.KeyboardlsFavoritesttabCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC57088Sdf.A01 = true;
                                        AbstractC57088Sdf.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC57088Sdf.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        InterfaceC44608KzS interfaceC44608KzS = c58573TUz.A08;
                        Context context = c58573TUz.A01;
                        FbUserSession fbUserSession = c58573TUz.A02;
                        AbstractC93764aE.A0j(1, interfaceC44608KzS, context, fbUserSession);
                        FavoritesTabImplementation favoritesTabImplementation = new FavoritesTabImplementation();
                        favoritesTabImplementation.A03 = interfaceC44608KzS;
                        favoritesTabImplementation.A00 = context;
                        favoritesTabImplementation.A01 = fbUserSession;
                        favoritesTabImplementation.A02 = C273318u.A00(777);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58573TUz.A06 = favoritesTabImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c58573TUz.A0C = obj;
                } catch (Exception e2) {
                    c58573TUz.A0C = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58573TUz.A0C != C1Y5.A03;
    }

    public static boolean A03(C58573TUz c58573TUz) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c58573TUz.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58573TUz.A04;
            c1ye.A02("stickers.keyboardls.generatedtab.core.tabs.GeneratedTabImplementation");
            try {
                try {
                    C4H2 c4h2 = c58573TUz.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.stickers.keyboardls.generatedtab.plugins.core.KeyboardlsGeneratedtabCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57089Sdg.A00;
                        if (i2 != i || (bool = AbstractC57089Sdg.A01) == null) {
                            if (AbstractC57089Sdg.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("stickers.keyboardls.generatedtab.core.KeyboardlsGeneratedtabCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC57089Sdg.A01 = C18P.A0b(C1CO.A08(), 36319566307343806L);
                                        AbstractC57089Sdg.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57089Sdg.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        InterfaceC44608KzS interfaceC44608KzS = c58573TUz.A08;
                        Context context = c58573TUz.A01;
                        FbUserSession fbUserSession = c58573TUz.A02;
                        AbstractC93764aE.A0j(1, interfaceC44608KzS, context, fbUserSession);
                        GeneratedTabImplementation generatedTabImplementation = new GeneratedTabImplementation();
                        generatedTabImplementation.A03 = interfaceC44608KzS;
                        generatedTabImplementation.A00 = context;
                        generatedTabImplementation.A01 = fbUserSession;
                        generatedTabImplementation.A02 = C273318u.A00(148123);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58573TUz.A07 = generatedTabImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c58573TUz.A0D = obj;
                } catch (Exception e2) {
                    c58573TUz.A0D = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58573TUz.A0D != C1Y5.A03;
    }

    public static boolean A04(C58573TUz c58573TUz) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c58573TUz.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58573TUz.A04;
            c1ye.A02("stickers.keyboardls.recenttab.core.tabs.RecentTabImplementation");
            try {
                try {
                    C4H2 c4h2 = c58573TUz.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.stickers.keyboardls.recenttab.plugins.core.KeyboardlsRecenttabCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57090Sdh.A00;
                        if (i2 != i || (bool = AbstractC57090Sdh.A01) == null) {
                            if (AbstractC57090Sdh.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("stickers.keyboardls.recenttab.core.KeyboardlsRecenttabCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC57090Sdh.A01 = true;
                                        AbstractC57090Sdh.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57090Sdh.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = c58573TUz.A01;
                        RecentTabImplementation recentTabImplementation = new RecentTabImplementation();
                        recentTabImplementation.A01 = new C271918d(context, 132387);
                        recentTabImplementation.A00 = C271918d.A00(778);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58573TUz.A09 = recentTabImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c58573TUz.A0E = obj;
                } catch (Exception e2) {
                    c58573TUz.A0E = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58573TUz.A0E != C1Y5.A03;
    }

    public static boolean A05(C58573TUz c58573TUz) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (c58573TUz.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58573TUz.A04;
            c1ye.A02("stickers.keyboardls.searchtab.core.tabs.SearchTabImplementation");
            try {
                try {
                    C4H2 c4h2 = c58573TUz.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.stickers.keyboardls.searchtab.plugins.core.SearchTabKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57091Sdi.A00;
                        if (i2 != i || (bool = AbstractC57091Sdi.A01) == null) {
                            if (AbstractC57091Sdi.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("stickers.keyboardls.searchtab.core.SearchTabKillSwitch");
                                try {
                                    try {
                                        AbstractC57091Sdi.A01 = Boolean.valueOf(((C1A9) C272118f.A01(66220)).A06(30, false));
                                        AbstractC57091Sdi.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC57091Sdi.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    c58573TUz.A0F = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e2) {
                    c58573TUz.A0F = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58573TUz.A0F != C1Y5.A03;
    }

    public static boolean A06(C58573TUz c58573TUz) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (c58573TUz.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c58573TUz.A04;
            c1ye.A02("stickers.keyboardls.stickerpacktab.core.tabs.StickerPackTabsImplementation");
            try {
                try {
                    C4H2 c4h2 = c58573TUz.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.stickers.keyboardls.stickerpacktab.plugins.core.KeyboardlsStickerpacktabCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57092Sdj.A00;
                        if (i2 != i || (bool = AbstractC57092Sdj.A01) == null) {
                            if (AbstractC57092Sdj.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("stickers.keyboardls.stickerpacktab.core.KeyboardlsStickerpacktabCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC57092Sdj.A01 = true;
                                        AbstractC57092Sdj.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC57092Sdj.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = c58573TUz.A01;
                        StickerPackTabsImplementation stickerPackTabsImplementation = new StickerPackTabsImplementation();
                        stickerPackTabsImplementation.A02 = C271918d.A00(69269);
                        stickerPackTabsImplementation.A01 = C271918d.A00(164132);
                        stickerPackTabsImplementation.A00 = new C271918d(context, 132386);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c58573TUz.A0A = stickerPackTabsImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c58573TUz.A0G = obj;
                } catch (Exception e2) {
                    c58573TUz.A0G = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c58573TUz.A0G != C1Y5.A03;
    }
}
