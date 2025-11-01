package p000X;

import android.content.Context;
import com.facebook.video.heroplayer.setting.HeroPlayerSetting;
import java.io.IOException;
import java.util.AbstractCollection;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: X.R9f, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54518R9f implements InterfaceC50486OUy {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C131986Jb A01;
    public final /* synthetic */ HeroPlayerSetting A02;

    public C54518R9f(Context context, C131986Jb c131986Jb, HeroPlayerSetting heroPlayerSetting) {
        this.A01 = c131986Jb;
        this.A02 = heroPlayerSetting;
        this.A00 = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    @Override // p000X.InterfaceC50486OUy
    public /* bridge */ /* synthetic */ void accept(Object obj) throws IOException {
        QOF qofA00;
        ?? r0;
        AbstractCollection abstractCollection = (AbstractCollection) obj;
        C24750yX.A0G(abstractCollection, 0);
        C131986Jb c131986Jb = this.A01;
        HeroPlayerSetting heroPlayerSetting = this.A02;
        Context context = this.A00;
        C139426fs c139426fs = C139426fs.A07;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        EnumC131996Jc enumC131996Jc = c131986Jb.A08;
        if (enumC131996Jc == EnumC131996Jc.DASH_VOD || enumC131996Jc == EnumC131996Jc.DASH_LIVE) {
            try {
                C6NL c6nlA02 = C6N8.A02(c131986Jb.A06, new PM5(context, heroPlayerSetting, c131986Jb.A0K, false), c131986Jb.A0B);
                C17700kr c17700kr = C17700kr.A00;
                if (c6nlA02 != null && (qofA00 = C6NL.A00(c6nlA02, 0)) != null && (r0 = qofA00.A03) != 0) {
                    c17700kr = r0;
                }
                Iterator it = c17700kr.iterator();
                while (it.hasNext()) {
                    QXX qxxA0Z = AbstractC50863Ofy.A0Z(it);
                    if (qxxA0Z != null) {
                        int i = qxxA0Z.A05;
                        if (Integer.valueOf(i) != null) {
                            if (i == 1) {
                                hashSetA0x.add(Pf2.A0Q);
                            } else if (i == 2) {
                                hashSetA0x.add(Pf2.A0R);
                            }
                        }
                    }
                }
            } catch (C155187Mq unused) {
            }
        } else {
            hashSetA0x.add(Pf2.A0Q);
            hashSetA0x.add(Pf2.A0R);
        }
        abstractCollection.addAll(hashSetA0x);
    }
}
