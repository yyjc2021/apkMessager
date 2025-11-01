package p000X;

import com.facebook.stickers.model.Sticker;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KVI implements Runnable {
    public static final String __redex_internal_original_name = "AvatarContentSearchUtil$StickerMerger$requestRecentStickers$1";
    public final /* synthetic */ C142776m2 A00;
    public final /* synthetic */ K5X A01;

    public KVI(C142776m2 c142776m2, K5X k5x) {
        this.A00 = c142776m2;
        this.A01 = k5x;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C142776m2 c142776m2 = this.A00;
            K5X k5x = this.A01;
            ImmutableList immutableList = c142776m2.A00(k5x.A02).A00;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((Sticker) next).A0A == EnumC143496nE.AVATAR) {
                    arrayListA0t.add(next);
                }
            }
            synchronized (k5x.A04) {
                k5x.A07 = arrayListA0t;
            }
            K5X.A00(k5x);
        } catch (Exception e) {
            K5X k5x2 = this.A01;
            k5x2.A09.execute(new KVH(k5x2, e));
        }
    }
}
