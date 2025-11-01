package p000X;

import com.facebook.messaging.photos.editing.ImageLayer;
import com.facebook.messaging.photos.editing.MediaOverlayLayer;
import com.facebook.messaging.photos.editing.SmartStickerLayer;
import com.facebook.messaging.photos.editing.StickerLayer;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.photos.editing.layer.TextLayer;
import com.facebook.stickers.model.Sticker;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JaO */
/* loaded from: classes8.dex */
public final class C40994JaO {
    public int A00;
    public ImmutableList A01;
    public int A02;
    public final List A06 = AnonymousClass001.A0t();
    public final C41734Jmf A03 = new C41734Jmf();
    public final HashMap A05 = AnonymousClass001.A0w();
    public final HashMap A04 = AnonymousClass001.A0w();

    public Layer A00() {
        if (this.A01 == null) {
            return null;
        }
        Preconditions.checkArgument(!r0.isEmpty());
        return (Layer) C18N.A0p(this.A01);
    }

    public Layer A01(int i) {
        if (i < 0) {
            return null;
        }
        List list = this.A06;
        if (i < list.size()) {
            return (Layer) list.get(i);
        }
        return null;
    }

    public ImmutableList A02(Layer layer) {
        String str = layer.A0B;
        if (str == null) {
            return ImmutableList.m411of((Object) layer);
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = this.A06.iterator();
        while (it.hasNext()) {
            Layer layerA0w = AbstractC36435HSq.A0w(it);
            if (str.equals(layerA0w.A0B)) {
                builder.add((Object) layerA0w);
            }
        }
        return builder.build();
    }

    public ImmutableList A03(Class cls) {
        ImmutableList.Builder builder = ImmutableList.builder();
        for (int i = 0; i < this.A06.size(); i++) {
            Layer layerA01 = A01(i);
            if (layerA01 != null && cls.isInstance(layerA01)) {
                builder.add((Object) layerA01);
            }
        }
        return builder.build();
    }

    public void A04() {
        C4GG c4ggA0p = AbstractC36437HSs.A0p(this.A06);
        while (c4ggA0p.hasNext()) {
            A06(AbstractC36435HSq.A0w(c4ggA0p));
        }
    }

    public void A05(Layer layer) {
        if (layer instanceof TextLayer) {
            this.A00++;
        } else if (layer instanceof StickerLayer) {
            Sticker sticker = ((StickerLayer) layer).A00;
            HashMap map = this.A05;
            String str = sticker.A0D;
            Object obj = map.get(str);
            Integer numA0m = AbstractC36436HSr.A0m();
            if (obj == null) {
                map.put(str, numA0m);
            } else {
                map.put(str, AbstractC22360AkL.A0m(map.get(str)));
            }
            HashMap map2 = this.A04;
            String str2 = sticker.A0F;
            if (map2.get(str2) != null) {
                numA0m = AbstractC22360AkL.A0m(map2.get(str2));
            }
            map2.put(str2, numA0m);
        } else if (layer instanceof SmartStickerLayer) {
            this.A02++;
        }
        this.A06.add(layer);
        C41734Jmf c41734Jmf = this.A03;
        C38789IZr c38789IZr = new C38789IZr();
        c38789IZr.A00 = layer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c41734Jmf.A03(c38789IZr);
        if (layer instanceof MediaOverlayLayer) {
            return;
        }
        A07(A02(layer));
    }

    public void A06(Layer layer) {
        List list = this.A06;
        int iIndexOf = list.indexOf(layer);
        if (iIndexOf >= 0) {
            if (layer instanceof TextLayer) {
                this.A00--;
            } else if (layer instanceof StickerLayer) {
                Sticker sticker = ((StickerLayer) layer).A00;
                HashMap map = this.A05;
                String str = sticker.A0D;
                if (map.get(str) != null) {
                    AnonymousClass001.A1E(str, map, AnonymousClass001.A01(map.get(str)) - 1);
                    if (AnonymousClass001.A01(map.get(str)) == 0) {
                        map.remove(str);
                    }
                }
                HashMap map2 = this.A04;
                String str2 = sticker.A0F;
                if (map2.get(str2) != null) {
                    AnonymousClass001.A1E(str2, map2, AnonymousClass001.A01(map2.get(str2)) - 1);
                    if (AnonymousClass001.A01(map2.get(str2)) == 0) {
                        map2.remove(str2);
                    }
                }
            } else if (layer instanceof SmartStickerLayer) {
                this.A02--;
            }
            list.remove(layer);
            C41734Jmf c41734Jmf = this.A03;
            C38790IZs c38790IZs = new C38790IZs();
            c38790IZs.A00 = layer;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c41734Jmf.A03(c38790IZs);
            ImmutableList immutableList = this.A01;
            if (immutableList != null) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    if (layer == it.next()) {
                        int iMin = Math.min(AnonymousClass001.A05(list), iIndexOf);
                        A07(iMin >= 0 ? A02((Layer) list.get(iMin)) : null);
                        return;
                    }
                }
            }
        }
    }

    public void A07(ImmutableList immutableList) {
        ImmutableList immutableList2;
        if (immutableList == null || (immutableList2 = this.A01) == null || !immutableList2.equals(immutableList)) {
            ImmutableList immutableList3 = this.A01;
            this.A01 = immutableList;
            if (immutableList != null) {
                C4GG it = immutableList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    List list = this.A06;
                    int iIndexOf = list.indexOf(next);
                    if ((next instanceof StickerLayer) || (next instanceof ImageLayer)) {
                        list.remove(iIndexOf);
                        list.add(next);
                    }
                }
            }
            C41734Jmf c41734Jmf = this.A03;
            J3Q j3q = new J3Q();
            j3q.A00 = immutableList;
            j3q.A01 = immutableList3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c41734Jmf.A03(j3q);
        }
    }
}
