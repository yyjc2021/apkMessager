package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.RAi, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54547RAi implements InterfaceC56179RxJ {
    public static final int A05 = (int) Math.pow(2.0d, 15.0d);
    public static final int A06 = (int) Math.pow(2.0d, 16.0d);
    public int A00;
    public ByteBuffer A01;
    public Map A03 = AnonymousClass001.A0w();
    public Map A02 = AnonymousClass001.A0w();
    public final List A04 = AnonymousClass001.A0t();

    public static final ByteBuffer A00(ByteBuffer byteBuffer, List list, long j) {
        C24750yX.A0G(byteBuffer, 1);
        C24750yX.A0G(C0RG.A01, 3);
        if (AbstractC18580mU.A00(AbstractC53639QUj.A00(list, TimeUnit.MICROSECONDS, j, false), 1.0f)) {
            return byteBuffer;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.clear();
        while (byteBuffer.hasRemaining()) {
            byteBufferDuplicate.putShort((short) (byteBuffer.getShort() * r2));
        }
        byteBufferDuplicate.flip();
        return byteBufferDuplicate;
    }

    @Override // p000X.InterfaceC56001Ru4
    public void A5h(MediaEffect mediaEffect) {
        if (!isEffectSupported(mediaEffect)) {
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(mediaEffect, "MediaEffect: ", AnonymousClass001.A0k()));
        }
        this.A04.add(mediaEffect);
    }

    @Override // p000X.InterfaceC56001Ru4
    public void A5i(MediaEffect mediaEffect, String str) {
        if (!this.A02.containsKey(str) || !isEffectSupported(mediaEffect)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Track Name: ");
            sbA0k.append(str);
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(mediaEffect, ", MediaEffect: ", sbA0k));
        }
        List listA0y = AbstractC44810L6p.A0y(str, this.A02);
        if (listA0y != null) {
            listA0y.add(mediaEffect);
        }
    }

    @Override // p000X.InterfaceC56001Ru4
    public void AHU(C52650Pqy c52650Pqy) {
        HashMap mapA0E = c52650Pqy.A04.A0E(PfR.A02);
        Collection collectionValues = mapA0E != null ? mapA0E.values() : Collections.emptyList();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayListA0t.add(((C53778Qax) it.next()).A02);
        }
        this.A03 = AnonymousClass001.A0w();
        this.A02 = AnonymousClass001.A0w();
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            this.A02.put(it2.next(), AnonymousClass001.A0t());
        }
        this.A00 = c52650Pqy.A03.A00 * 1024 * 2;
    }

    @Override // p000X.InterfaceC56001Ru4
    public void AOV(String str) {
        C18N.A1O(str, false, this.A03);
    }

    @Override // p000X.InterfaceC56001Ru4
    public void AQh(String str) {
        C18N.A1O(str, true, this.A03);
    }

    @Override // p000X.InterfaceC56001Ru4
    public void CoW(MediaEffect mediaEffect) {
        if (!isEffectSupported(mediaEffect)) {
            throw AnonymousClass001.A0p();
        }
        this.A04.remove(mediaEffect);
    }

    @Override // p000X.InterfaceC56001Ru4
    public void CoY(MediaEffect mediaEffect, String str) {
        if (!this.A02.containsKey(str) || !isEffectSupported(mediaEffect)) {
            throw AnonymousClass001.A0p();
        }
        List listA0y = AbstractC44810L6p.A0y(str, this.A02);
        if (listA0y != null) {
            listA0y.remove(mediaEffect);
        }
    }

    @Override // p000X.InterfaceC56179RxJ
    public Map applyEffects(Map map, long j) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            Object key = entryA13.getKey();
            ByteBuffer byteBufferA00 = (ByteBuffer) entryA13.getValue();
            boolean zEquals = Boolean.TRUE.equals(this.A03.get(key));
            List listA0y = AbstractC44810L6p.A0y(key, this.A02);
            if (listA0y == null) {
                listA0y = AnonymousClass001.A0t();
            }
            if (zEquals) {
                byteBufferA00 = A00(A00(byteBufferA00, listA0y, j), this.A04, j);
            }
            mapA0w.put(key, byteBufferA00);
        }
        return mapA0w;
    }

    @Override // p000X.InterfaceC56001Ru4
    public int getWarmupDurationInSec() {
        return 0;
    }

    @Override // p000X.InterfaceC56001Ru4
    public boolean isEffectSupported(MediaEffect mediaEffect) {
        return (mediaEffect instanceof P6T) || (mediaEffect instanceof P6N);
    }

    @Override // p000X.InterfaceC56001Ru4
    public ByteBuffer process(Map map, long j) {
        ByteBuffer byteBufferA0l = this.A01;
        if (byteBufferA0l == null) {
            byteBufferA0l = AbstractC44813L6s.A0l(this.A00);
            this.A01 = byteBufferA0l;
        }
        byteBufferA0l.clear();
        Map mapApplyEffects = applyEffects(map, j);
        for (int i = 0; i < this.A00; i += 2) {
            Iterator itA0v = C18O.A0v(mapApplyEffects);
            short s = 0;
            while (itA0v.hasNext()) {
                Object next = itA0v.next();
                if (Boolean.TRUE.equals(this.A03.get(next))) {
                    short s2 = ((ByteBuffer) mapApplyEffects.get(next)).getShort(i);
                    int i2 = A05;
                    int i3 = s + i2;
                    int i4 = s2 + i2;
                    int i5 = (i3 >= i2 || i4 >= i2) ? (((i3 + i4) * 2) - ((i3 * i4) / i2)) - A06 : (i3 * i4) / i2;
                    int i6 = A06;
                    if (i5 == i6) {
                        i5 = i6 - 1;
                    }
                    s = (short) (i5 - i2);
                }
            }
            this.A01.putShort(s);
        }
        this.A01.flip();
        return this.A01;
    }

    @Override // p000X.InterfaceC56001Ru4
    public void warmup(Map map, long j) {
    }
}
