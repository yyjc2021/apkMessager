package p000X;

import android.net.Uri;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.stickers.model.Sticker;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Hrc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37484Hrc extends AbstractC57285SkJ {

    /* renamed from: $t */
    public final int f2216$t;

    public C37484Hrc(int i) {
        this.f2216$t = i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC57285SkJ
    public /* bridge */ /* synthetic */ boolean A01(Object obj, Object obj2) {
        boolean zA0V;
        Sticker stickerA00;
        switch (this.f2216$t) {
            case 0:
                JB8 jb8 = (JB8) obj;
                JB8 jb82 = (JB8) obj2;
                C24750yX.A0I(jb8, jb82);
                return jb8.A04(jb82);
            case 1:
                BaseItem baseItem = (BaseItem) obj;
                BaseItem baseItem2 = (BaseItem) obj2;
                C24750yX.A0I(baseItem, baseItem2);
                Uri uri = baseItem.A02;
                Uri uri2 = baseItem2.A02;
                return (uri == null || uri2 == null) ? AbstractC57752iI.A00(uri, uri2) : C24750yX.areEqual(uri.toString(), uri2.toString());
            case 2:
                C23934BRl c23934BRl = (C23934BRl) obj;
                C23934BRl c23934BRl2 = (C23934BRl) obj2;
                zA0V = C24750yX.A0V(c23934BRl, c23934BRl2);
                if (c23934BRl.A01 == c23934BRl2.A01) {
                    List list = c23934BRl.A06;
                    int size = list.size();
                    List list2 = c23934BRl2.A06;
                    if (size == list2.size()) {
                        Iterator it = list.iterator();
                        int i = 0;
                        while (it.hasNext()) {
                            int i2 = i + 1;
                            if (C24750yX.areEqual(((BSi) list2.get(i)).A03, ((BSi) it.next()).A03)) {
                                i = i2;
                            }
                        }
                        return zA0V;
                    }
                }
                return false;
            case 3:
                C40884JWn c40884JWn = (C40884JWn) obj;
                C40884JWn c40884JWn2 = (C40884JWn) obj2;
                zA0V = C24750yX.A0V(c40884JWn, c40884JWn2);
                if (c40884JWn.A01 == c40884JWn2.A01) {
                    Sticker stickerA002 = c40884JWn.A00();
                    if (stickerA002 != null || c40884JWn2.A00() != null) {
                        if (stickerA002 == null || (stickerA00 = c40884JWn2.A00()) == null) {
                            return false;
                        }
                        if (!C24750yX.areEqual(stickerA002.A08, stickerA00.A08)) {
                            return false;
                        }
                        Sticker stickerA003 = c40884JWn.A00();
                        Uri uri3 = stickerA003 != null ? stickerA003.A01 : null;
                        Sticker stickerA004 = c40884JWn2.A00();
                        return C24750yX.areEqual(uri3, stickerA004 != null ? stickerA004.A01 : null);
                    }
                    return zA0V;
                }
                return false;
            default:
                return false;
        }
    }

    @Override // p000X.AbstractC57285SkJ
    public /* bridge */ /* synthetic */ boolean A02(Object obj, Object obj2) {
        Sticker stickerA00;
        switch (this.f2216$t) {
            case 0:
                JB8 jb8 = (JB8) obj;
                JB8 jb82 = (JB8) obj2;
                C24750yX.A0I(jb8, jb82);
                return jb8.A05(jb82);
            case 1:
                BaseItem baseItem = (BaseItem) obj;
                BaseItem baseItem2 = (BaseItem) obj2;
                boolean zA0V = C24750yX.A0V(baseItem, baseItem2);
                if (baseItem.A01() == baseItem2.A01() && C24750yX.areEqual(baseItem.A09, baseItem2.A09)) {
                    return zA0V;
                }
                return false;
            case 2:
                C23934BRl c23934BRl = (C23934BRl) obj;
                C23934BRl c23934BRl2 = (C23934BRl) obj2;
                C24750yX.A0I(c23934BRl, c23934BRl2);
                return C24750yX.areEqual(c23934BRl.A04, c23934BRl2.A04);
            case 3:
                C40884JWn c40884JWn = (C40884JWn) obj;
                C40884JWn c40884JWn2 = (C40884JWn) obj2;
                boolean zA0V2 = C24750yX.A0V(c40884JWn, c40884JWn2);
                if (c40884JWn.A01 != c40884JWn2.A01) {
                    return false;
                }
                Sticker stickerA002 = c40884JWn.A00();
                if (stickerA002 == null && c40884JWn2.A00() == null) {
                    return zA0V2;
                }
                if (stickerA002 == null || (stickerA00 = c40884JWn2.A00()) == null) {
                    return false;
                }
                return C24750yX.areEqual(stickerA002.A0D, stickerA00.A0D);
            default:
                return false;
        }
    }
}
