package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.messaging.montage.model.art.ArtAsset;
import com.facebook.messaging.montage.model.art.ArtItem;
import com.facebook.messaging.montage.model.art.ImageAsset;
import com.facebook.messaging.montage.model.art.TextAsset;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.H8y, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35960H8y implements C4LW {

    /* renamed from: $t */
    public final int f2052$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public C35960H8y(Object obj, Object obj2, int i) {
        this.f2052$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    public static final ArrayList A00(ImmutableList immutableList, ImmutableList immutableList2) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
            HT4 ht4A0Q = ECF.A0Q(ht4A0V, C58462jc.class, -102393834);
            if (ht4A0Q != null && ht4A0Q.A0n() != null) {
                ImageAsset imageAsset = new ImageAsset(FKP.IMAGE, ht4A0V);
                imageAsset.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(imageAsset);
            }
        }
        C4GG c4ggA0e2 = C18N.A0e(immutableList2);
        while (c4ggA0e2.hasNext()) {
            TextAsset textAsset = new TextAsset(FKP.TEXT, c4ggA0e2.next());
            textAsset.A00 = 0;
            textAsset.A02 = null;
            textAsset.A01 = null;
            textAsset.A04 = null;
            textAsset.A03 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA0t.add(textAsset);
        }
        return arrayListA0t;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2052$t) {
            case 0:
                C24750yX.A0G(th, 0);
                AbstractC22352AkD.A1V(this.A00, th);
                break;
            case 1:
                C24750yX.A0G(th, 0);
                C34700Gds c34700Gds = (C34700Gds) this.A01;
                C92154So c92154So = (C92154So) this.A00;
                List list = C34700Gds.A08;
                C273418w.A0E(c34700Gds.A05).execute(new RunnableC36073HDp(c92154So, c34700Gds, th));
                break;
            default:
                C24750yX.A0G(th, 0);
                C18960nH.A0Q("MyMontageThreadKeyLoader", th, "Failed to fetch the logged-in user's Montage thread FBID.");
                ((C868542h) this.A01).A00 = false;
                break;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        Object obj2;
        HT4 ht4A0N;
        HT4 ht4A0N2;
        HT4 ht4A0J2;
        Uri uriA04;
        String strA0n;
        String strA0n2;
        switch (this.f2052$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C30859EdA.class, -190003431, 718736302)) != null) {
                    CM5 cm5 = CM5.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                    if (ht4A0J.A0h(cm5, -1377763017) != null) {
                        Enum enumA0h = ht4A0J.A0h(cm5, -1377763017);
                        if (enumA0h != null) {
                            ((Function2) this.A01).invoke(enumA0h, ht4A0J.A0t(-681114121));
                            break;
                        }
                    }
                }
                ((Function1) this.A00).invoke(ECF.A1I("Failed to fetch verification status"));
                break;
            case 1:
                if (obj != null && (obj2 = ((AbstractC1519679d) obj).A03) != null) {
                    HT4 ht42 = (HT4) obj2;
                    if (ht42 != null && (ht4A0N2 = AbstractC22353AkE.A0N(ht42, C58462jc.class, 1927467784)) != null && (ht4A0J2 = C18N.A0J(ht4A0N2, C31116EhK.class, -1045292299, 1433846567)) != null) {
                        List list = C34700Gds.A08;
                        C92154So c92154So = (C92154So) this.A00;
                        String str = c92154So.A02;
                        String strA0t = ht4A0N2.A0t(-1308851074);
                        String strA0t2 = ht4A0J2.A0t(-538310583);
                        String strA0v = ht4A0J2.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerMontageCompositionBakeType", -326499872);
                        HT4 ht4A0J3 = C18N.A0J(ht4A0J2, C31115EhJ.class, 1330532588, -1922803995);
                        HT4 ht4A0J4 = C18N.A0J(ht4A0J2, C30767Ebe.class, 1430247244, 1666496619);
                        ImmutableList immutableListA0c = ht4A0J2.A0c(233872103, C58462jc.class, 2086273132);
                        if (immutableListA0c == null) {
                            immutableListA0c = C18N.A0c();
                        }
                        ImmutableList immutableListA0c2 = ht4A0J2.A0c(-1204326699, C58462jc.class, -1929595768);
                        if (immutableListA0c2 == null) {
                            immutableListA0c2 = C18N.A0c();
                        }
                        ImmutableList immutableListA0c3 = ht4A0J2.A0c(-1753640102, C58462jc.class, 2086273132);
                        if (immutableListA0c3 == null) {
                            immutableListA0c3 = C18N.A0c();
                        }
                        ImmutableList immutableListA0c4 = ht4A0J2.A0c(809769986, C58462jc.class, -1929595768);
                        if (immutableListA0c4 == null) {
                            immutableListA0c4 = C18N.A0c();
                        }
                        String str2 = strA0v;
                        ArrayList arrayListA00 = A00(immutableListA0c, immutableListA0c2);
                        ArrayList arrayListA002 = A00(immutableListA0c3, immutableListA0c4);
                        Uri uriA042 = null;
                        if (ht4A0J3 == null || (strA0n2 = ht4A0J3.A0n()) == null) {
                            uriA04 = null;
                        } else {
                            try {
                                uriA04 = C0C4.A04(strA0n2);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                                uriA04 = null;
                            }
                        }
                        if (ht4A0J4 != null && (strA0n = ht4A0J4.A0n()) != null) {
                            try {
                                uriA042 = C0C4.A04(strA0n);
                            } catch (SecurityException | UnsupportedOperationException unused2) {
                                uriA042 = null;
                            }
                        }
                        if (strA0v == null) {
                            str2 = "";
                        }
                        EnumC32505FMz enumC32505FMzA00 = EnumC32505FMz.A00(str2);
                        C24750yX.A0C(enumC32505FMzA00);
                        G64 g64 = new G64();
                        g64.A0F = strA0t2;
                        g64.A02 = enumC32505FMzA00;
                        Preconditions.checkNotNull(arrayListA00);
                        g64.A09 = ImmutableList.copyOf((Collection) arrayListA00);
                        g64.A0A = ImmutableList.sortedCopyOf(AbstractC40221pF.A00(ArtAsset.A00), arrayListA002);
                        g64.A01 = uriA04;
                        g64.A00 = uriA042;
                        g64.A0B = str;
                        g64.A0C = strA0t;
                        ArtItem artItem = new ArtItem(g64);
                        C34700Gds c34700Gds = (C34700Gds) this.A01;
                        C273418w.A0E(c34700Gds.A05).execute(new RunnableC36072HDo(c92154So, c34700Gds, artItem));
                        break;
                    } else {
                        C34700Gds c34700Gds2 = (C34700Gds) this.A01;
                        List list2 = C34700Gds.A08;
                        C0NH c0nhA06 = C273418w.A06(c34700Gds2.A04);
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("MessengerMontageArtPickerComposition model is null for sectionId: ");
                        C92154So c92154So2 = (C92154So) this.A00;
                        sbA0k.append(c92154So2.A02);
                        sbA0k.append(", compositionId: ");
                        sbA0k.append(c92154So2.A00);
                        sbA0k.append(", andsectionTitle: ");
                        c0nhA06.DBI("ArtItemLoader", AnonymousClass001.A0e((ht42 == null || (ht4A0N = AbstractC22353AkE.A0N(ht42, C58462jc.class, 1927467784)) == null) ? null : ht4A0N.A0t(-1308851074), sbA0k));
                        C273418w.A0E(c34700Gds2.A05).execute(new RunnableC36073HDp(c92154So2, c34700Gds2, null));
                        break;
                    }
                } else {
                    C34700Gds c34700Gds3 = (C34700Gds) this.A01;
                    C92154So c92154So3 = (C92154So) this.A00;
                    List list3 = C34700Gds.A08;
                    C273418w.A0E(c34700Gds3.A05).execute(new RunnableC36073HDp(c92154So3, c34700Gds3, null));
                    break;
                }
                break;
            default:
                Number number = (Number) obj;
                C868542h c868542h = (C868542h) this.A01;
                c868542h.A00 = false;
                if (number != null) {
                    long jLongValue = number.longValue();
                    if (jLongValue != 0) {
                        User userAwz = c868542h.A01.Awz();
                        if (jLongValue != (userAwz != null ? userAwz.A0R : 0L)) {
                            C18960nH.A0E("MyMontageThreadKeyLoader", "Fetch failed. Montage thread FBID has changed");
                            break;
                        }
                    }
                    if (jLongValue == 0 || c868542h.A00((FbUserSession) this.A00, jLongValue)) {
                        C868642i c868642i = c868542h.A05;
                        C18N.A1I(C868642i.A00(c868642i).edit(), C868642i.A01(c868642i).A05(C57782iL.A0Y, AbstractC76793hO.A00(511), true), true);
                        break;
                    }
                }
                break;
        }
    }
}
