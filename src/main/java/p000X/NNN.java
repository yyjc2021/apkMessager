package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.connectionstatus.FbDataConnectionManager;
import com.facebook.richdocument.fonts.FontResourceCache$FontResourceEntry;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NNN {
    public static final Map A07 = new LGT(9);
    public Context A00;
    public LruCache A01;
    public C0NH A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public static final Object A00(FbUserSession fbUserSession, C49364Nmo c49364Nmo, NNN nnn, InterfaceC09350Kg interfaceC09350Kg) {
        String str = c49364Nmo.A00;
        String str2 = c49364Nmo.A01;
        String str3 = c49364Nmo.A02;
        C26133CTe c26133CTe = new C26133CTe();
        c26133CTe.A00 = str;
        c26133CTe.A01 = str2;
        c26133CTe.A02 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Object objA0D = C273418w.A0D(nnn.A04);
        C48397N2p c48397N2p = new C48397N2p(c26133CTe.A00, c26133CTe.A01);
        Set set = C49193Nj6.A05;
        if (set.contains(c48397N2p)) {
            return null;
        }
        set.add(c48397N2p);
        return AbstractC42681u7.A00(interfaceC09350Kg, AbstractC43031uk.A02(C0RG.A01), new C22684Apk(c48397N2p, objA0D, (Object) null, c26133CTe, fbUserSession, (InterfaceC09350Kg) null, 37));
    }

    private final ArrayList A01(ImmutableList immutableList) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashSet hashSetA02 = A02(immutableList);
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C49364Nmo c49364Nmo = (C49364Nmo) c4ggA0e.next();
            C24750yX.A0F(c49364Nmo);
            if (((C48112Mtw) C273418w.A0D(this.A06)).A00.get(new C48397N2p(c49364Nmo.A00, c49364Nmo.A01)) == null) {
                arrayListA0t.add(c49364Nmo);
            }
        }
        C27N c27nA03 = C27C.A03(hashSetA02, C18N.A0y(((M1q) C273418w.A0D(this.A05)).A02(hashSetA02).keySet()));
        if (!c27nA03.isEmpty()) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Iterator<E> it = c27nA03.iterator();
            while (it.hasNext()) {
                C46443M1r c46443M1r = (C46443M1r) it.next();
                hashSetA0x.add(new C48397N2p(c46443M1r.A01, c46443M1r.A02));
            }
            C4GG c4ggA0e2 = C18N.A0e(immutableList);
            while (c4ggA0e2.hasNext()) {
                C49364Nmo c49364Nmo2 = (C49364Nmo) c4ggA0e2.next();
                C24750yX.A0F(c49364Nmo2);
                if (hashSetA0x.contains(new C48397N2p(c49364Nmo2.A00, c49364Nmo2.A01))) {
                    arrayListA0t.add(c49364Nmo2);
                }
            }
        }
        return arrayListA0t;
    }

    private final HashSet A02(ImmutableList immutableList) {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            C49364Nmo c49364Nmo = (C49364Nmo) c4ggA0e.next();
            C24750yX.A0F(c49364Nmo);
            FontResourceCache$FontResourceEntry fontResourceCache$FontResourceEntry = (FontResourceCache$FontResourceEntry) ((C48112Mtw) C273418w.A0D(this.A06)).A00.get(new C48397N2p(c49364Nmo.A00, c49364Nmo.A01));
            if (fontResourceCache$FontResourceEntry != null) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (C0DB.A00(fontResourceCache$FontResourceEntry.mFonts)) {
                    Iterator<String> it = fontResourceCache$FontResourceEntry.mFonts.iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        String str = fontResourceCache$FontResourceEntry.mName;
                        String str2 = fontResourceCache$FontResourceEntry.mVersion;
                        C18Q.A0W(str, str2, strA0h);
                        C46443M1r c46443M1r = new C46443M1r();
                        c46443M1r.A01 = str;
                        c46443M1r.A02 = str2;
                        c46443M1r.A00 = strA0h;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(c46443M1r);
                    }
                }
                hashSetA0x.addAll(arrayListA0t);
            }
        }
        return hashSetA0x;
    }

    public final ImmutableList A03(FbUserSession fbUserSession, ImmutableList immutableList) {
        C24750yX.A0G(fbUserSession, 0);
        ArrayList arrayListA01 = A01(immutableList);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = arrayListA01.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Integer num = C0RG.A00;
            C43081up c43081upA06 = AbstractC43031uk.A06(num);
            builderA0x.add((Object) AbstractC42681u7.A01(num, C0AR.A00, new C22471AmB(next, fbUserSession, this, null, 28), c43081upA06));
        }
        return C1C4.A01(builderA0x);
    }

    public final HashMap A04(FbUserSession fbUserSession, ImmutableList immutableList) {
        Object objCreateFromFile;
        HashMap mapA0w = null;
        C24750yX.A0G(fbUserSession, 0);
        ArrayList arrayListA01 = A01(immutableList);
        if (arrayListA01.isEmpty()) {
            HashMap mapA02 = ((M1q) C273418w.A0D(this.A05)).A02(A02(immutableList));
            mapA0w = AnonymousClass001.A0w();
            Iterator itA10 = AnonymousClass001.A10(mapA02);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                C46443M1r c46443M1r = (C46443M1r) entryA13.getKey();
                Uri uri = (Uri) entryA13.getValue();
                if (mapA02.containsKey(c46443M1r)) {
                    LruCache lruCache = this.A01;
                    objCreateFromFile = lruCache.get(c46443M1r);
                    if (objCreateFromFile == null) {
                        try {
                            String path = uri.getPath();
                            if (path == null) {
                                path = "";
                            }
                            objCreateFromFile = Typeface.createFromFile(AnonymousClass001.A0G(path));
                            lruCache.put(c46443M1r, objCreateFromFile);
                        } catch (Exception e) {
                            HashMap mapA022 = ((M1q) C273418w.A0D(this.A05)).A02(C18N.A13(c46443M1r));
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("fontCacheKey: ");
                            sbA0k.append(c46443M1r);
                            sbA0k.append(", found: ");
                            sbA0k.append(!mapA022.isEmpty());
                            this.A02.softReport(NNN.class.getSimpleName(), sbA0k.toString(), e);
                        }
                    }
                } else {
                    objCreateFromFile = null;
                }
                mapA0w.put(c46443M1r.A00, objCreateFromFile);
            }
        } else {
            C24750yX.A0C(((FbDataConnectionManager) C273418w.A0D(this.A03)).A06());
            Iterator it = arrayListA01.iterator();
            while (it.hasNext()) {
                AbstractC42681u7.A02(null, null, new C29049DmB(null, this, fbUserSession, it.next(), null, 29), AbstractC93754aD.A10(), 3);
            }
        }
        return mapA0w;
    }
}
