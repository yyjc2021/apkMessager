package p000X;

import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerPack;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Njj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49205Njj implements C4G2 {

    /* renamed from: $t */
    public final int f2877$t;
    public final Object A00;
    public final Object A01;

    public C49205Njj(Object obj, Object obj2, int i) {
        this.f2877$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    @Override // p000X.C4G2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        AbstractC46714MMu abstractC46714MMu;
        int i;
        StickerPack stickerPack;
        Function1 function1;
        Integer num;
        Function1 function12;
        Function1 function13;
        Object c25834CGc;
        Function1 function14;
        Function1 function15;
        switch (this.f2877$t) {
            case 0:
                J2M j2m = (J2M) obj2;
                C24750yX.A0G(j2m, 1);
                List list = j2m.A00;
                C24750yX.A0G(list, 0);
                if (list.isEmpty()) {
                    return;
                }
                ((OV2) this.A01).CWj((Sticker) list.get(0));
                return;
            case 1:
                abstractC46714MMu = (AbstractC46714MMu) obj2;
                i = 1;
                C24750yX.A0G(abstractC46714MMu, 1);
                if (abstractC46714MMu instanceof M1U) {
                    Function1 function16 = (Function1) this.A00;
                    M1U m1u = (M1U) abstractC46714MMu;
                    stickerPack = m1u.A00;
                    int iOrdinal = m1u.A01.ordinal();
                    function12 = function16;
                    function1 = function16;
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            function15 = function16;
                            if (iOrdinal != 2) {
                                throw C18N.A16();
                            }
                            num = C0RG.A0C;
                            function14 = function15;
                            C24750yX.A0H(stickerPack, i, num);
                            C25833CGb c25833CGb = new C25833CGb();
                            c25833CGb.A00 = stickerPack;
                            c25833CGb.A01 = num;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c25834CGc = c25833CGb;
                            function13 = function14;
                            function13.invoke(c25834CGc);
                            return;
                        }
                        num = C0RG.A01;
                        function14 = function12;
                        C24750yX.A0H(stickerPack, i, num);
                        C25833CGb c25833CGb2 = new C25833CGb();
                        c25833CGb2.A00 = stickerPack;
                        c25833CGb2.A01 = num;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c25834CGc = c25833CGb2;
                        function13 = function14;
                        function13.invoke(c25834CGc);
                        return;
                    }
                    num = C0RG.A00;
                    function14 = function1;
                    C24750yX.A0H(stickerPack, i, num);
                    C25833CGb c25833CGb22 = new C25833CGb();
                    c25833CGb22.A00 = stickerPack;
                    c25833CGb22.A01 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c25834CGc = c25833CGb22;
                    function13 = function14;
                    function13.invoke(c25834CGc);
                    return;
                }
                if (!(abstractC46714MMu instanceof M1T)) {
                    Function1 function17 = (Function1) this.A00;
                    c25834CGc = new C25835CGd();
                    function13 = function17;
                } else if (!(abstractC46714MMu instanceof M1S)) {
                    C18960nH.A0G("StickerPackMetadataLoaderImpl", AnonymousClass001.A0Z(abstractC46714MMu, "Result type not mapped: ", AnonymousClass001.A0k()));
                    return;
                } else {
                    Function1 function18 = (Function1) this.A00;
                    c25834CGc = new C25834CGc();
                    function13 = function18;
                }
                function13.invoke(c25834CGc);
                return;
            default:
                abstractC46714MMu = (AbstractC46714MMu) obj2;
                i = 1;
                C24750yX.A0G(abstractC46714MMu, 1);
                if (abstractC46714MMu instanceof M1U) {
                    Function1 function19 = (Function1) this.A00;
                    M1U m1u2 = (M1U) abstractC46714MMu;
                    stickerPack = m1u2.A00;
                    int iOrdinal2 = m1u2.A01.ordinal();
                    function12 = function19;
                    function1 = function19;
                    if (iOrdinal2 != 0) {
                        if (iOrdinal2 != 1) {
                            function15 = function19;
                            if (iOrdinal2 != 2) {
                                throw C18N.A16();
                            }
                            num = C0RG.A0C;
                            function14 = function15;
                            C24750yX.A0H(stickerPack, i, num);
                            C25833CGb c25833CGb222 = new C25833CGb();
                            c25833CGb222.A00 = stickerPack;
                            c25833CGb222.A01 = num;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c25834CGc = c25833CGb222;
                            function13 = function14;
                            function13.invoke(c25834CGc);
                            return;
                        }
                        num = C0RG.A01;
                        function14 = function12;
                        C24750yX.A0H(stickerPack, i, num);
                        C25833CGb c25833CGb2222 = new C25833CGb();
                        c25833CGb2222.A00 = stickerPack;
                        c25833CGb2222.A01 = num;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c25834CGc = c25833CGb2222;
                        function13 = function14;
                        function13.invoke(c25834CGc);
                        return;
                    }
                    num = C0RG.A00;
                    function14 = function1;
                    C24750yX.A0H(stickerPack, i, num);
                    C25833CGb c25833CGb22222 = new C25833CGb();
                    c25833CGb22222.A00 = stickerPack;
                    c25833CGb22222.A01 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c25834CGc = c25833CGb22222;
                    function13 = function14;
                    function13.invoke(c25834CGc);
                    return;
                }
                if (!(abstractC46714MMu instanceof M1T)) {
                }
                function13.invoke(c25834CGc);
                return;
        }
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
        if (this.f2877$t == 0) {
            J2M j2m = (J2M) obj2;
            C24750yX.A0G(j2m, 1);
            List list = j2m.A00;
            C24750yX.A0G(list, 0);
            if (list.isEmpty()) {
                return;
            }
            ((OV2) this.A01).CWj((Sticker) list.get(0));
        }
    }
}
