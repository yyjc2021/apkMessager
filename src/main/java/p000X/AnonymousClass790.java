package p000X;

import android.util.Pair;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.790 */
/* loaded from: classes4.dex */
public final class AnonymousClass790 implements InterfaceC162817jQ {

    /* renamed from: $t */
    public final int f387$t;
    public final Object A00;

    public AnonymousClass790(Object obj, int i) {
        this.f387$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC162817jQ
    public /* bridge */ /* synthetic */ Object AHC(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10) {
        ImmutableList immutableList;
        C143726nf c143726nf;
        ImmutableMap immutableMap;
        switch (this.f387$t) {
            case 0:
                AbstractCollection abstractCollectionM411of = (AbstractCollection) obj;
                C24750yX.A0G(abstractCollectionM411of, 1);
                if (obj2 != null) {
                    abstractCollectionM411of = ImmutableList.m411of(obj2);
                }
                ArrayList arrayList = new ArrayList();
                if (abstractCollectionM411of == null) {
                    C24750yX.A0F(abstractCollectionM411of);
                }
                Iterator it = abstractCollectionM411of.iterator();
                while (it.hasNext()) {
                    Object c143726nf2 = (InterfaceC161587hM) it.next();
                    AbstractC93754aD.A1J(c143726nf2);
                    if (AbstractC140736iB.A00 != null) {
                        if ((c143726nf2 instanceof C143726nf) && (c143726nf = (C143726nf) c143726nf2) != null) {
                            C142566lf c142566lf = c143726nf.A01;
                            C74D c74d = new C74D();
                            c74d.A0W = AnonymousClass001.A0x();
                            C2N6.A06(c142566lf);
                            if (c142566lf == null) {
                                throw new NullPointerException("mBannerPosition");
                            }
                            c74d.A00 = c142566lf.A00;
                            c74d.A01 = c142566lf.A01;
                            c74d.A0D = c142566lf.A0D;
                            c74d.A07 = c142566lf.A07;
                            c74d.A0E = c142566lf.A0E;
                            c74d.A02 = c142566lf.A02;
                            String str = c142566lf.A0I;
                            c74d.A0I = str;
                            c74d.A0J = c142566lf.A0J;
                            c74d.A0F = c142566lf.A0F;
                            c74d.A03 = c142566lf.A03;
                            String str2 = c142566lf.A0K;
                            c74d.A0K = str2;
                            c74d.A0L = c142566lf.A0L;
                            c74d.A0G = c142566lf.A0G;
                            c74d.A04 = c142566lf.A04;
                            String str3 = c142566lf.A0M;
                            c74d.A0M = str3;
                            c74d.A0N = c142566lf.A0N;
                            CharSequence charSequence = c142566lf.A0B;
                            c74d.A0B = charSequence;
                            c74d.A09 = c142566lf.A09;
                            c74d.A0O = c142566lf.A0O;
                            c74d.A0P = c142566lf.A0P;
                            c74d.A0Q = c142566lf.A0Q;
                            c74d.A0R = c142566lf.A0R;
                            c74d.A05 = c142566lf.A05;
                            c74d.A0S = c142566lf.A0S;
                            c74d.A0T = c142566lf.A0T;
                            c74d.A0X = c142566lf.A0X;
                            c74d.A0Y = c142566lf.A0Y;
                            c74d.A0A = c142566lf.A0A;
                            c74d.A0H = c142566lf.A0H;
                            c74d.A06 = c142566lf.A06;
                            c74d.A0U = c142566lf.A0U;
                            c74d.A0Z = c142566lf.A0Z;
                            c74d.A0V = c142566lf.A0V;
                            c74d.A08 = c142566lf.A08;
                            c74d.A0C = c142566lf.A0C;
                            c74d.A0W = C18N.A0y(c142566lf.A0W);
                            CharSequence charSequenceA01 = c142566lf.A01();
                            c74d.A02(charSequenceA01 != null ? AbstractC157667aQ.A00(AbstractC140736iB.A00, String.valueOf(charSequenceA01)) : null);
                            String strA00 = AbstractC157667aQ.A00(AbstractC140736iB.A00, str);
                            if (strA00 == null) {
                                strA00 = "";
                            }
                            c74d.A03(strA00);
                            String strA002 = AbstractC157667aQ.A00(AbstractC140736iB.A00, str2);
                            if (strA002 == null) {
                                strA002 = "";
                            }
                            c74d.A05(strA002);
                            String strA003 = AbstractC157667aQ.A00(AbstractC140736iB.A00, str3);
                            if (strA003 == null) {
                                strA003 = "";
                            }
                            c74d.A0M = strA003;
                            String strA004 = AbstractC157667aQ.A00(AbstractC140736iB.A00, String.valueOf(charSequence));
                            c74d.A0B = strA004 != null ? strA004 : "";
                            InterstitialTriggerContext interstitialTriggerContext = AbstractC140736iB.A00;
                            c74d.A0Z = (interstitialTriggerContext == null || (immutableMap = interstitialTriggerContext.A00) == null) ? false : C24750yX.areEqual(immutableMap.get("override_primary_button_as_secondary_button"), "true");
                            c143726nf2 = new C143726nf(c143726nf.A00, new C142566lf(c74d));
                        }
                    }
                    arrayList.add(c143726nf2);
                }
                ImmutableList.m410of();
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayList);
                if (immutableListCopyOf != null) {
                    return new C171257z1(immutableListCopyOf);
                }
                C2N6.A07(immutableListCopyOf, "bannerModels");
                throw C0RU.createAndThrow();
            case 1:
                C186358pr c186358pr = (C186358pr) obj;
                C186398pv c186398pv = (C186398pv) obj2;
                C74F c74f = (C74F) obj3;
                C24750yX.A0G(c186358pr, 1);
                if (c186398pv == null) {
                    c186398pv = (C186398pv) c186358pr.A03;
                }
                if (c74f == null) {
                    c74f = (C74F) c186358pr.A02;
                }
                C60X c60x = (C60X) c186358pr.A01;
                MigComposerColorTheme migComposerColorTheme = (MigComposerColorTheme) c186358pr.A05;
                C130886Ds c130886Ds = (C130886Ds) c186358pr.A06;
                Capabilities capabilities = (Capabilities) c186358pr.A04;
                C142566lf c142566lf2 = (C142566lf) c186358pr.A00;
                C24750yX.A0G(c60x, 0);
                C24750yX.A0G(c142566lf2, 4);
                C24750yX.A0G(c186398pv, 5);
                C24750yX.A0G(c74f, 6);
                return new C186358pr(c186398pv, migComposerColorTheme, c142566lf2, capabilities, c130886Ds, c74f, c60x);
            case 2:
                C130386Bn c130386Bn = (C130386Bn) obj;
                C130386Bn c130386Bn2 = (C130386Bn) obj2;
                C24750yX.A0G(c130386Bn2, 2);
                if (c130386Bn == null || (immutableList = c130386Bn.A0A) == null || immutableList.isEmpty()) {
                    return c130386Bn2;
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                ImmutableList immutableList2 = c130386Bn2.A0A;
                C24750yX.A0C(immutableList2);
                builder.addAll(C81J.A00(immutableList, immutableList2));
                builder.addAll(immutableList2);
                ImmutableList immutableListBuild = builder.build();
                C130356Bk c130356Bk = new C130356Bk(c130386Bn2);
                c130356Bk.A02(immutableListBuild);
                return new C130386Bn(c130356Bk);
            default:
                return Pair.create(obj, obj2);
        }
    }
}
