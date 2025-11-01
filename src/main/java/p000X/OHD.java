package p000X;

import android.net.Uri;
import android.util.Log;
import com.facebook.distribgw.client.regionhint.DGWRegionHintManager;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.xapp.messaging.threadview.model.doc.Doc;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* loaded from: classes9.dex */
public final class OHD implements Callable {

    /* renamed from: $t */
    public final int f3019$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public OHD(int i, Object obj, Object obj2, Object obj3, boolean z) {
        this.f3019$t = i;
        this.A02 = obj;
        this.A01 = obj3;
        this.A00 = obj2;
        this.A03 = z;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        String str;
        ImmutableList immutableList;
        switch (this.f3019$t) {
            case 2:
                JQE jqe = (JQE) this.A00;
                ImmutableCollection immutableCollection = (ImmutableCollection) this.A01;
                boolean z = this.A03;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A02;
                CircularArtPickerView circularArtPickerView = jqe.A01;
                ImmutableList.Builder builder = ImmutableList.builder();
                C4GG it = immutableCollection.iterator();
                while (it.hasNext()) {
                    BaseItem baseItem = (BaseItem) it.next();
                    if (baseItem.A01 != null || baseItem.A02 != null) {
                        builder.add((Object) baseItem);
                    }
                }
                ImmutableList immutableListBuild = builder.build();
                JYI jyi = circularArtPickerView.A0H;
                if ((jyi != null ? jyi.A00 : null) == EnumC39797Iv4.A03) {
                    ArrayList arrayListA19 = AbstractC44812L6r.A19(immutableListBuild);
                    Iterator<E> it2 = immutableListBuild.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        BaseItem baseItem2 = (BaseItem) next;
                        if ((baseItem2 instanceof EffectItem) && (immutableList = ((EffectItem) baseItem2).A0N) != null && immutableList.contains(PhE.POSTCAPTURE_PHOTO)) {
                            arrayListA19.add(next);
                        }
                    }
                    immutableListBuild = C18N.A0d(arrayListA19);
                }
                if (!z) {
                    return immutableListBuild;
                }
                ImmutableList.Builder builder2 = ImmutableList.builder();
                ImmutableList.Builder builder3 = ImmutableList.builder();
                ImmutableList.Builder builder4 = ImmutableList.builder();
                ImmutableList.Builder builder5 = ImmutableList.builder();
                ImmutableList.Builder builder6 = ImmutableList.builder();
                C4GG it3 = immutableListBuild.iterator();
                int i = 0;
                int i2 = 0;
                while (it3.hasNext()) {
                    BaseItem baseItem3 = (BaseItem) it3.next();
                    if (baseItem3 instanceof EffectItem) {
                        AbstractC36549HYc abstractC36549HYc = (AbstractC36549HYc) C1C7.A02(circularArtPickerView.getContext(), anonymousClass473, 114903);
                        JYI jyi2 = circularArtPickerView.A0H;
                        if (jyi2 == null || (str = jyi2.A03) == null || !str.equals(((EffectItem) baseItem3).A0d)) {
                            EffectItem effectItem = (EffectItem) baseItem3;
                            if (effectItem.A0p) {
                                builder3.add((Object) baseItem3);
                            } else if (abstractC36549HYc.A06(effectItem)) {
                                if (i < 3) {
                                    builder4.add((Object) baseItem3);
                                } else if (i2 < 3) {
                                    builder5.add((Object) baseItem3);
                                    i2++;
                                }
                            }
                            i++;
                        } else {
                            builder2.add((Object) baseItem3);
                        }
                    }
                    builder6.add((Object) baseItem3);
                }
                ImmutableList.Builder builder7 = ImmutableList.builder();
                ECG.A1P(builder2, builder7);
                ECG.A1P(builder3, builder7);
                ECG.A1P(builder4, builder7);
                ECG.A1P(builder6, builder7);
                ECG.A1P(builder5, builder7);
                return builder7.build();
            case 3:
                C48654NEs c48654NEs = (C48654NEs) this.A02;
                Object obj = this.A01;
                Doc doc = (Doc) this.A00;
                boolean z2 = this.A03;
                Uri uri = doc.A02;
                C24750yX.A0C(uri);
                C03G c03gA0x = AbstractC22352AkD.A0x();
                if (C24750yX.areEqual(uri.getScheme(), DGWRegionHintManager.SERVICE_KEY_MSYS)) {
                    ((C4LK) C273418w.A0D(c48654NEs.A01)).A00(uri).A04(new C27985DHh(1, doc, c03gA0x, c48654NEs, obj));
                } else if (z2) {
                    C48654NEs.A00(uri, c48654NEs);
                } else {
                    C48654NEs.A01(doc, c48654NEs, c48654NEs.A00.getContentResolver().openInputStream(uri));
                }
                return C0Es.A00;
            default:
                NLW nlw = (NLW) this.A02;
                C4H3 c4h3 = (C4H3) this.A00;
                boolean z3 = this.A03;
                Class<?> cls = c4h3.getClass();
                C02M.A05(AbstractC34521e6.A00(cls), 1523869723);
                int iIncrementAndGet = NLW.A08.incrementAndGet();
                C0M4 c0m4 = nlw.A04.A00;
                C18N.A0W(c0m4).markerStart(9699343, iIncrementAndGet, "type", AbstractC34521e6.A00(cls));
                try {
                    try {
                        String name = cls.getName();
                        C24750yX.A0C(name);
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        RuntimeException runtimeException = null;
                        int i3 = 0;
                        do {
                            try {
                                c4h3.AG0();
                                if (sbA0k.length() != 0) {
                                    C273418w.A06(nlw.A01).DBI(AbstractC10760Rg.A0Z("clearInternal-recovered-", name), AnonymousClass001.A0Z(sbA0k, "Hit exceptions before successfully clearing: ", AnonymousClass001.A0k()));
                                }
                                C18N.A0W(c0m4).markerAnnotate(9699343, iIncrementAndGet, "isProfileSwitch", z3);
                                C18N.A0W(c0m4).markerEnd(9699343, iIncrementAndGet, (short) 2);
                                C02M.A00(-2055590634);
                                return null;
                            } catch (RuntimeException e) {
                                AnonymousClass001.A1H(sbA0k, e);
                                String stackTraceString = Log.getStackTraceString(e);
                                C24750yX.A0C(stackTraceString);
                                sbA0k.append(stackTraceString);
                                if (runtimeException == null) {
                                    runtimeException = e;
                                }
                                try {
                                    Thread.sleep(30L);
                                } catch (InterruptedException unused) {
                                }
                                i3++;
                            }
                        } while (i3 <= 2);
                        C273418w.A06(nlw.A01).DBR(AbstractC10760Rg.A0Z("clearInternal-failed-", name), AnonymousClass001.A0Z(sbA0k, "All retries failed for clearing: ", AnonymousClass001.A0k()));
                        throw runtimeException;
                    } catch (RuntimeException e2) {
                        C18N.A0W(c0m4).markerEnd(9699343, iIncrementAndGet, (short) 3);
                        throw e2;
                    }
                } catch (Throwable th) {
                    C02M.A00(-1090186560);
                    throw th;
                }
        }
    }
}
