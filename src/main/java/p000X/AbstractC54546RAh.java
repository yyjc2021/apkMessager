package p000X;

import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.RAh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54546RAh implements InterfaceC56179RxJ {
    public QPT A00;
    public int A01;
    public ByteBuffer A02;

    public final QPT A00() {
        QPT qpt = this.A00;
        if (qpt != null) {
            return qpt;
        }
        C24750yX.A0O("effectTrackManager");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC56001Ru4
    public void A5h(MediaEffect mediaEffect) {
        if (!isEffectSupported(mediaEffect)) {
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(mediaEffect, "MediaEffect: ", AnonymousClass001.A0k()));
        }
        A00().A00.add(mediaEffect);
    }

    @Override // p000X.InterfaceC56001Ru4
    public void A5i(MediaEffect mediaEffect, String str) {
        if (!isEffectSupported(mediaEffect)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Track Name: ");
            sbA0k.append(str);
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(mediaEffect, ", MediaEffect: ", sbA0k));
        }
        Map map = A00().A01;
        Object objA0t = map.get(str);
        if (objA0t == null) {
            objA0t = AnonymousClass001.A0t();
            map.put(str, objA0t);
        }
        ((List) objA0t).add(mediaEffect);
    }

    @Override // p000X.InterfaceC56001Ru4
    public void AHU(C52650Pqy c52650Pqy) {
        int i = c52650Pqy.A01;
        QPT qpt = new QPT();
        qpt.A02 = C18N.A10();
        qpt.A01 = C18N.A10();
        qpt.A00 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = qpt;
        int i2 = c52650Pqy.A00;
        int i3 = c52650Pqy.A03.A00;
        int i4 = i3 * 1024 * 2;
        this.A01 = i4;
        if (this.A02 == null) {
            this.A02 = AbstractC44813L6s.A0l(i4);
        }
        onConfigure(i, r2.A01, 1024, i3, i2);
    }

    @Override // p000X.InterfaceC56001Ru4
    public void AOV(String str) {
        C18N.A1O(str, false, A00().A02);
    }

    @Override // p000X.InterfaceC56001Ru4
    public void AQh(String str) {
        C18N.A1O(str, true, A00().A02);
    }

    @Override // p000X.InterfaceC56001Ru4
    public void CoW(MediaEffect mediaEffect) {
        if (!isEffectSupported(mediaEffect)) {
            throw AnonymousClass001.A0p();
        }
        A00().A00.remove(mediaEffect);
    }

    @Override // p000X.InterfaceC56001Ru4
    public void CoY(MediaEffect mediaEffect, String str) {
        if (!isEffectSupported(mediaEffect)) {
            throw AnonymousClass001.A0p();
        }
        List listA0y = AbstractC44810L6p.A0y(str, A00().A01);
        if (listA0y != null) {
            listA0y.remove(mediaEffect);
        }
    }

    @Override // p000X.InterfaceC56179RxJ
    public abstract Map applyEffects(Map map, long j);

    @Override // p000X.InterfaceC56001Ru4
    public int getWarmupDurationInSec() {
        return 0;
    }

    @Override // p000X.InterfaceC56001Ru4
    public abstract boolean isEffectSupported(MediaEffect mediaEffect);

    public abstract short mixPCMAudioSamples(short s, short s2);

    public abstract void onConfigure(int i, double d, int i2, int i3, int i4);

    @Override // p000X.InterfaceC56001Ru4
    public ByteBuffer process(Map map, long j) {
        Short shValueOf;
        C24750yX.A0G(map, 0);
        ByteBuffer byteBuffer = this.A02;
        if (byteBuffer == null) {
            throw AnonymousClass001.A0P("This method should not be called without having called configure()");
        }
        byteBuffer.clear();
        Map mapApplyEffects = applyEffects(map, j);
        for (int i = 0; i < this.A01; i += 2) {
            Iterator itA0v = C18O.A0v(mapApplyEffects);
            short sMixPCMAudioSamples = 0;
            while (itA0v.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0v);
                if (A00().A01(strA0h)) {
                    ByteBuffer byteBuffer2 = (ByteBuffer) mapApplyEffects.get(strA0h);
                    if (byteBuffer2 == null || (shValueOf = Short.valueOf(byteBuffer2.getShort(i))) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    sMixPCMAudioSamples = mixPCMAudioSamples(sMixPCMAudioSamples, shValueOf.shortValue());
                }
            }
            byteBuffer.putShort(sMixPCMAudioSamples);
        }
        byteBuffer.flip();
        return byteBuffer;
    }

    @Override // p000X.InterfaceC56001Ru4
    public void warmup(Map map, long j) {
    }
}
