package p000X;

import android.content.Context;
import android.util.LruCache;
import com.facebook.inject.FbInjector;
import com.facebook.richdocument.fonts.FontResourceCache$FontResourceEntry;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.Mtw */
/* loaded from: classes9.dex */
public final class C48112Mtw {
    public final LruCache A00;
    public final File A03;
    public final C0M4 A02 = C271818c.A00(98421);
    public final C0M4 A01 = AbstractC93744aC.A0G();

    public C48112Mtw() {
        List<FontResourceCache$FontResourceEntry> listAsList;
        Context contextA00 = FbInjector.A00();
        this.A00 = new LruCache(100);
        this.A03 = AnonymousClass001.A0F(contextA00.getCacheDir(), "fontResourceCache.json");
        LruCache lruCache = this.A00;
        lruCache.evictAll();
        try {
            File file = this.A03;
            if (file.exists()) {
                C47P c47p = (C47P) this.A02.get();
                AbstractC72713Vx abstractC72713Vx = C47P.A00;
                Object[] objArr = (Object[]) c47p.A0K(c47p._jsonFactory.A0H(file), c47p._typeFactory.A0A(FontResourceCache$FontResourceEntry[].class));
                if (objArr == null || (listAsList = Arrays.asList(objArr)) == null) {
                    return;
                }
                for (FontResourceCache$FontResourceEntry fontResourceCache$FontResourceEntry : listAsList) {
                    lruCache.put(new C48397N2p(fontResourceCache$FontResourceEntry.mName, fontResourceCache$FontResourceEntry.mVersion), fontResourceCache$FontResourceEntry);
                }
            }
        } catch (IOException e) {
            C18N.A0I(this.A01).softReport(AbstractC22351AkC.A00(315), "Failed to load font resource cache file fontResourceCache.json", e);
        }
    }
}
