package p000X;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.gestures.UpdatableAnimationState;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.layout.DefaultLazyKey;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ty9 */
/* loaded from: classes11.dex */
public final class C59817Ty9 implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f3430$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C59817Ty9(int i, Object obj, Object obj2, Object obj3) {
        this.f3430$t = i;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A02 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:184:0x0215, code lost:
    
        if (r5.A09 == false) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0217, code lost:
    
        r2 = p000X.C56417S5l.A02(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x021b, code lost:
    
        if (r2 == null) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0223, code lost:
    
        if (p000X.C56417S5l.A04(r5, r2, r5.A00) != true) goto L190;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0225, code lost:
    
        r5.A09 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0228, code lost:
    
        r4.A00 = p000X.C56417S5l.A00(r3, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0230, code lost:
    
        return p000X.C0Es.A00;
     */
    /* JADX WARN: Removed duplicated region for block: B:159:0x017e  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke() {
        StringBuilder sbA0n;
        switch (this.f3430$t) {
            case 0:
                C56417S5l c56417S5l = (C56417S5l) this.A00;
                UpdatableAnimationState updatableAnimationState = (UpdatableAnimationState) this.A01;
                UBN ubn = (UBN) this.A02;
                TEO teo = c56417S5l.A01;
                while (true) {
                    C59779TxW c59779TxW = teo.A00;
                    if (c59779TxW.A00 == 0) {
                        break;
                    } else {
                        int i = c59779TxW.A00;
                        if (i == 0) {
                            throw new NoSuchElementException("MutableVector is empty.");
                        }
                        TNO tno = (TNO) ((C57243SjV) c59779TxW.A01[i - 1]).A00.invoke();
                        if (tno != null && !C56417S5l.A04(c56417S5l, tno, c56417S5l.A00)) {
                            break;
                        } else {
                            ((C57243SjV) c59779TxW.A06(c59779TxW.A00 - 1)).A01.resumeWith(C0Es.A00);
                        }
                    }
                }
                break;
            case 1:
                U7V u7v = (U7V) this.A00;
                LazyListState lazyListState = (LazyListState) this.A01;
                TBV tbv = (TBV) this.A02;
                TZI tzi = (TZI) u7v.getValue();
                C09710Mg c09710Mg = (C09710Mg) lazyListState.A09.A02.A03.getValue();
                TZL tzl = new TZL();
                C58436TFi c58436TFi = tzi.A00;
                int i2 = c09710Mg.A00;
                if (i2 < 0) {
                    throw AnonymousClass001.A0P("negative nearestRange.first");
                }
                int iA07 = AbstractC50863Ofy.A07(c58436TFi.A00, 1, c09710Mg.A01);
                if (iA07 >= i2) {
                    int i3 = (iA07 - i2) + 1;
                    tzl.A02 = new Object[i3];
                    tzl.A00 = i2;
                    C56375S3u c56375S3u = new C56375S3u(i3);
                    int i4 = c58436TFi.A00;
                    if (i2 >= i4) {
                        sbA0n = AnonymousClass001.A0n("Index ");
                        sbA0n.append(i2);
                    } else if (iA07 < i4) {
                        C59779TxW c59779TxW2 = c58436TFi.A02;
                        int iA00 = AbstractC57362Sm2.A00(c59779TxW2, i2);
                        int i5 = ((Sfz) c59779TxW2.A01[iA00]).A01;
                        while (i5 <= iA07) {
                            Sfz sfz = (Sfz) c59779TxW2.A01[iA00];
                            Function1 function1 = ((TZK) ((InterfaceC60057U5r) sfz.A02)).A00;
                            int i6 = sfz.A01;
                            int iMax = Math.max(i2, i6);
                            int iMin = Math.min(iA07, (sfz.A00 + i6) - 1);
                            if (iMax <= iMin) {
                                while (true) {
                                    if (function1 != null) {
                                        Object objInvoke = function1.invoke(Integer.valueOf(iMax - i6));
                                        Object obj = objInvoke;
                                        if (objInvoke == null) {
                                            DefaultLazyKey defaultLazyKey = new DefaultLazyKey();
                                            defaultLazyKey.A00 = iMax;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            obj = defaultLazyKey;
                                        }
                                        c56375S3u.A08(obj, iMax);
                                        tzl.A02[iMax - tzl.A00] = obj;
                                        if (iMax != iMin) {
                                            iMax++;
                                        }
                                    }
                                }
                            }
                            i5 += sfz.A00;
                            iA00++;
                        }
                        tzl.A01 = c56375S3u;
                    } else {
                        sbA0n = AnonymousClass001.A0n("Index ");
                        sbA0n.append(iA07);
                    }
                    sbA0n.append(", size ");
                    throw new IndexOutOfBoundsException(AbstractC93734aB.A1A(sbA0n, i4));
                }
                C56375S3u c56375S3u2 = AbstractC57734SuI.A00;
                C24750yX.A0K(c56375S3u2, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
                tzl.A01 = c56375S3u2;
                tzl.A02 = new Object[0];
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                TZF tzf = new TZF();
                tzf.A02 = lazyListState;
                tzf.A01 = tzi;
                tzf.A00 = tbv;
                tzf.A03 = tzl;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return tzf;
            case 2:
                C56419S5n c56419S5n = (C56419S5n) this.A00;
                TNO tnoA00 = C56419S5n.A00(c56419S5n, (InterfaceC60153UAx) this.A01, (Function0) this.A02);
                if (tnoA00 == null) {
                    return null;
                }
                C56417S5l c56417S5l2 = (C56417S5l) c56419S5n.A00;
                long j = c56417S5l2.A00;
                if (j == 0) {
                    throw AnonymousClass001.A0P("Expected BringIntoViewRequester to not be used before parents are placed.");
                }
                return tnoA00.A02(C56417S5l.A01(c56417S5l2, tnoA00, j) ^ (-9223372034707292160L));
            case 3:
                TSL tsl = (TSL) this.A01;
                U6D u6d = (U6D) this.A02;
                AbstractC58737Tbo abstractC58737Tbo = (AbstractC58737Tbo) tsl.A02;
                if (abstractC58737Tbo instanceof S8B) {
                    try {
                        String str = ((S8B) abstractC58737Tbo).A01;
                        try {
                            ((C58731Tbi) u6d).A00.startActivity(new Intent(AnonymousClass000.A00(198), Uri.parse(str)));
                        } catch (ActivityNotFoundException e) {
                            throw new IllegalArgumentException(AbstractC10760Rg.A0a("Can't open ", str, '.'), e);
                        }
                    } catch (IllegalArgumentException unused) {
                    }
                }
                return C0Es.A00;
            default:
                C57296Skj c57296Skj = (C57296Skj) this.A00;
                TWI twi = (TWI) this.A01;
                U7X u7x = (U7X) this.A02;
                if (c57296Skj != null) {
                    int iA01 = c57296Skj.A00;
                    if (iA01 < 0) {
                        iA01 += TWI.A01(twi);
                    }
                    twi.A0a(iA01 - twi.A00);
                }
                List listA00 = AbstractC57381SmL.A00(twi, null, twi.A00);
                C57297Skk c57297Skk = (C57297Skk) AbstractC12100Xa.A0X(listA00);
                Integer num = c57297Skk != null ? c57297Skk.A00 : null;
                List listACh = u7x.ACh();
                if (num != null && !listACh.isEmpty()) {
                    AbstractC12100Xa.A0U(listACh);
                    List listA0o = AbstractC12100Xa.A0o(listACh, 1);
                    C57297Skk c57297Skk2 = new C57297Skk();
                    c57297Skk2.A00 = num;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    listACh = AbstractC12100Xa.A0e(listA0o, C24750yX.A07(c57297Skk2));
                }
                return AbstractC12100Xa.A0e(listACh, listA00);
        }
    }
}
