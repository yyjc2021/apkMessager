package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbui.fonts.prefetch.FontPrefetcher;
import com.facebook.inject.FbInjector;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.4lh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99994lh {
    public final C273418w A03 = C273318u.A00(65552);
    public final C273418w A02 = C273518x.A00(132571);
    public final C273418w A00 = C273518x.A00(16422);
    public final C273418w A01 = C273518x.A00(65727);
    public final Map A05 = new HashMap();
    public final Map A04 = new HashMap();

    private final Typeface A00(EnumC99894lW enumC99894lW, C4G4 c4g4, int i) {
        Object obj;
        Typeface typefaceCreateFromAsset;
        Object objA00;
        Object obj2;
        String strA0V = i != -1 ? AbstractC10760Rg.A0V(enumC99894lW.name(), i) : enumC99894lW.name();
        Map map = this.A05;
        synchronized (map) {
            obj = map.get(strA0V);
        }
        if (obj == null) {
            AbstractC89774Gq abstractC89774Gq = enumC99894lW._fileDescriptor;
            if (abstractC89774Gq != null) {
                synchronized (this) {
                    Map map2 = this.A04;
                    if (map2.get(strA0V) == null) {
                        objA00 = ((C100044lm) this.A02.A00.get()).A00(abstractC89774Gq, c4g4, null);
                        map2.put(strA0V, objA00);
                    } else {
                        objA00 = map2.get(strA0V);
                    }
                    obj2 = map.get(strA0V);
                    if (obj2 == null) {
                        L79 l79 = (L79) objA00;
                        Typeface typeface = l79 != null ? (Typeface) l79.A00() : null;
                        map.put(strA0V, typeface);
                        obj2 = typeface;
                    }
                }
                typefaceCreateFromAsset = (Typeface) obj2;
            } else {
                if (enumC99894lW.assetFontName == null) {
                    throw AnonymousClass001.A0T(StringFormatUtil.formatStrLocaleSafe("The requested font, %s, does not have a backing source. You need to provide either a systemFontName, assetFontName, or a fileDescriptor.", enumC99894lW));
                }
                obj = null;
                try {
                    typefaceCreateFromAsset = Typeface.createFromAsset((FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02).getResources().getAssets(), AbstractC10760Rg.A0Z("fonts/", enumC99894lW.assetFontName));
                } catch (RuntimeException unused) {
                    typefaceCreateFromAsset = null;
                }
                if (typefaceCreateFromAsset == null) {
                    C273418w.A06(this.A01).DBI("TypefaceRepositoryImpl", StringFormatUtil.formatStrLocaleSafe("Requested font, %s, is a asset typeface and is not available.", enumC99894lW));
                } else {
                    map.put(strA0V, typefaceCreateFromAsset);
                }
            }
            obj = typefaceCreateFromAsset;
        }
        return (Typeface) obj;
    }

    public Typeface A01(EnumC99894lW enumC99894lW) {
        C24750yX.A0G(enumC99894lW, 0);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) this.A03.A00.get());
        return A00(enumC99894lW, C4G4.A02, -1);
    }

    public Typeface A02(EnumC99894lW enumC99894lW, final int i) {
        C24750yX.A0G(enumC99894lW, 0);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06((InterfaceC90234Iy) this.A03.A00.get());
        return A00(enumC99894lW, new C4G4(i) { // from class: X.4lt
            public final int A00;

            {
                this.A00 = i;
            }

            @Override // p000X.C4G4
            public /* bridge */ /* synthetic */ Object AIN(File file) {
                Typeface typefaceBuild = null;
                if (file == null) {
                    return null;
                }
                try {
                    Typeface.Builder builder = new Typeface.Builder(file);
                    int i2 = this.A00;
                    typefaceBuild = builder.setFontVariationSettings(AbstractC10760Rg.A0V("'wght' ", i2)).setWeight(i2).setItalic(false).build();
                    return typefaceBuild;
                } catch (RuntimeException unused) {
                    return typefaceBuild;
                }
            }
        }, i);
    }

    public void A03(EnumC99894lW enumC99894lW, final C5KB c5kb) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        final AbstractC89774Gq abstractC89774Gq = enumC99894lW._fileDescriptor;
        if (abstractC89774Gq == null) {
            throw AnonymousClass001.A0O();
        }
        ((Executor) this.A00.A00.get()).execute(new Runnable() { // from class: X.4lj
            public static final String __redex_internal_original_name = "TypefaceRepositoryImpl$prefetch$1";

            @Override // java.lang.Runnable
            public final void run() {
                FontPrefetcher fontPrefetcher;
                EnumC99894lW enumC99894lW2;
                String str;
                C99994lh c99994lh = this;
                AbstractC89774Gq abstractC89774Gq2 = abstractC89774Gq;
                C4G4 c4g4 = C4G4.A01;
                C5KB c5kb2 = c5kb;
                Object objA00 = ((L9T) c99994lh.A02.A00.get()).A00(abstractC89774Gq2, c4g4, c5kb2).A00();
                if (c5kb2 == null || objA00 == null) {
                    return;
                }
                if (c5kb2 instanceof C100034ll) {
                    C100034ll c100034ll = (C100034ll) c5kb2;
                    fontPrefetcher = c100034ll.A02;
                    enumC99894lW2 = c100034ll.A01;
                    str = "Optimistic VF App Lite";
                } else {
                    C55e c55e = (C55e) c5kb2;
                    fontPrefetcher = c55e.A02;
                    enumC99894lW2 = c55e.A01;
                    str = "Facebook Sans VF App";
                }
                FontPrefetcher.A00(enumC99894lW2, fontPrefetcher, str);
            }
        });
    }
}
