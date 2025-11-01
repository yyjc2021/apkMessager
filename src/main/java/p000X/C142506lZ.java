package p000X;

import android.content.ContentResolver;
import android.net.Uri;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.6lZ */
/* loaded from: classes4.dex */
public final class C142506lZ implements InterfaceC30157EAr {
    public C7m4 A00;
    public ImmutableList A01;
    public ImmutableList A02;
    public final LinkedHashMap A03;
    public final C142536lc A04;
    public final C142516la A05;
    public final Map A06;
    public final boolean A07;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.6lc] */
    public C142506lZ(ContentResolver contentResolver, AnonymousClass469 anonymousClass469, boolean z) {
        C24750yX.A0G(anonymousClass469, 2);
        this.A07 = z;
        this.A05 = new C142516la(contentResolver, anonymousClass469);
        this.A01 = ImmutableList.m410of();
        this.A02 = ImmutableList.m410of();
        this.A03 = new LinkedHashMap();
        this.A06 = new LinkedHashMap();
        this.A04 = new C7m4() { // from class: X.6lc
            @Override // p000X.C7m4
            public void C4H(Throwable th) {
                C7m4 c7m4;
                C142506lZ c142506lZ = this.A00;
                synchronized (c142506lZ) {
                    c7m4 = c142506lZ.A00;
                }
                if (c7m4 != null) {
                    c7m4.C4H(th);
                }
            }

            @Override // p000X.C7m4
            public void CC0() {
                C7m4 c7m4;
                C142506lZ c142506lZ = this.A00;
                synchronized (c142506lZ) {
                    c7m4 = c142506lZ.A00;
                }
                if (c7m4 != null) {
                    c7m4.CC0();
                }
            }

            @Override // p000X.C7m4
            public void CY6(ImmutableList immutableList) {
                ImmutableList immutableList2;
                C7m4 c7m4;
                C24750yX.A0G(immutableList, 0);
                C142506lZ c142506lZ = this.A00;
                synchronized (c142506lZ) {
                    c142506lZ.A01 = immutableList;
                    C142506lZ.A02(c142506lZ);
                    immutableList2 = c142506lZ.A02;
                    c7m4 = c142506lZ.A00;
                }
                if (c7m4 != null) {
                    c7m4.CY6(immutableList2);
                }
            }
        };
    }

    private final synchronized void A00() {
        this.A03.clear();
        this.A06.clear();
        this.A02 = ImmutableList.m410of();
        this.A01 = ImmutableList.m410of();
        this.A00 = null;
    }

    public static final void A01(GalleryMediaItem galleryMediaItem, C142506lZ c142506lZ, boolean z) {
        Map map = c142506lZ.A06;
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            C22423AlN c22423AlN = (C22423AlN) entryA13.getKey();
            int iA01 = AnonymousClass001.A01(entryA13.getValue());
            if (c22423AlN.A00(galleryMediaItem)) {
                C18N.A1N(c22423AlN, map, iA01 + (z ? 1 : -1));
            }
        }
    }

    public static final void A02(C142506lZ c142506lZ) {
        C22535AnF c22535AnF;
        int iIndexOf;
        LinkedHashMap linkedHashMap = c142506lZ.A03;
        ImmutableList immutableListA0d = C18N.A0d(linkedHashMap.keySet());
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator<E> it = c142506lZ.A01.iterator();
        while (it.hasNext()) {
            GalleryMediaItem galleryMediaItem = (GalleryMediaItem) it.next();
            Uri uri = galleryMediaItem.A06;
            C24750yX.A0C(uri);
            boolean zContainsKey = linkedHashMap.containsKey(uri);
            if (zContainsKey) {
                iIndexOf = immutableListA0d.indexOf(uri);
                if (!galleryMediaItem.A0B || galleryMediaItem.A01 != iIndexOf) {
                    c22535AnF = new C22535AnF(galleryMediaItem);
                    c22535AnF.A0B = true;
                    c22535AnF.A01 = iIndexOf;
                    galleryMediaItem = new GalleryMediaItem(c22535AnF);
                }
            } else if (galleryMediaItem.A0B) {
                c22535AnF = new C22535AnF(galleryMediaItem);
                c22535AnF.A0B = false;
                iIndexOf = -1;
                c22535AnF.A01 = iIndexOf;
                galleryMediaItem = new GalleryMediaItem(c22535AnF);
            }
            builderA0x.add((Object) galleryMediaItem);
            if (zContainsKey) {
                linkedHashMap.put(uri, galleryMediaItem);
            }
        }
        c142506lZ.A02 = builderA0x.build();
    }

    @NeverInline
    public final synchronized Collection A03() {
        Collection collectionUnmodifiableCollection;
        collectionUnmodifiableCollection = Collections.unmodifiableCollection(this.A03.values());
        C24750yX.A0C(collectionUnmodifiableCollection);
        return collectionUnmodifiableCollection;
    }

    @NeverInline
    public final void A04() {
        C7m4 c7m4;
        ImmutableList immutableList;
        synchronized (this) {
            this.A03.clear();
            this.A06.clear();
            A02(this);
            c7m4 = this.A00;
            immutableList = this.A02;
        }
        if (c7m4 != null) {
            c7m4.CY6(immutableList);
        }
    }

    public final boolean A05(C22423AlN c22423AlN) {
        Map map = this.A06;
        Object objValueOf = map.get(c22423AlN);
        if (objValueOf == null) {
            Collection collectionA03 = A03();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : collectionA03) {
                if (c22423AlN.A00((GalleryMediaItem) obj)) {
                    arrayListA0t.add(obj);
                }
            }
            objValueOf = Integer.valueOf(arrayListA0t.size());
            map.put(c22423AlN, objValueOf);
        }
        return AnonymousClass001.A01(objValueOf) == A03().size();
    }

    @Override // p000X.InterfaceC30157EAr
    public void APA() {
        C142516la.A00(this.A05);
    }

    @Override // p000X.InterfaceC30157EAr
    public void BTQ(EB8 eb8) {
        if (this.A07) {
            A00();
        }
        this.A05.BTQ(eb8);
    }

    @Override // p000X.InterfaceC30157EAr
    public boolean BYK() {
        return this.A05.BYK();
    }

    @Override // p000X.InterfaceC30157EAr
    public void Clo() {
        this.A05.Clo();
    }

    @Override // p000X.InterfaceC30157EAr
    public void Cwu(C7m4 c7m4) {
        C142536lc c142536lc;
        synchronized (this) {
            this.A00 = c7m4;
            c142536lc = c7m4 != null ? this.A04 : null;
        }
        this.A05.Cwu(c142536lc);
    }

    @Override // p000X.InterfaceC30157EAr
    public synchronized boolean Cy1(EB8 eb8) {
        if (!this.A05.Cy1(eb8)) {
            return false;
        }
        A00();
        return true;
    }
}
