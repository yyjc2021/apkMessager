package p000X;

import android.content.Context;
import android.media.MediaScannerConnection;
import android.webkit.MimeTypeMap;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.inbox2.activenow.model.GroupPresenceInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.service.model.SearchUserParams;
import com.facebook.messaging.service.model.SearchUserResult;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Function;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.EJj */
/* loaded from: classes7.dex */
public final class C30351EJj implements Function {

    /* renamed from: $t */
    public final int f1669$t;
    public final Object A00;
    public final Object A01;

    public C30351EJj(Object obj, Object obj2, int i) {
        this.f1669$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:423:0x044b, code lost:
    
        if (r0.Ac7(r4, true) == false) goto L424;
     */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0328  */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) throws IOException {
        ImmutableList.Builder builder;
        boolean z;
        EYC eyc;
        User user;
        ImmutableList immutableListBuild;
        ImmutableList immutableListBuild2;
        ImmutableList immutableListBuild3;
        TreeJNI treeJNIA0L;
        C31702Er3 c31702Er3A00;
        HT4 ht4A0J;
        C58462jc c58462jcA0K;
        String strA0m;
        C58462jc c58462jcA0K2;
        HT4 ht4A0J2;
        C58462jc c58462jcA0K3;
        ImmutableList immutableListA1K;
        Object obj2;
        boolean booleanValue;
        switch (this.f1669$t) {
            case 0:
                Collection collectionM410of = (ImmutableCollection) obj;
                if (collectionM410of == null) {
                    collectionM410of = ImmutableList.m410of();
                }
                ((C48332Ba) C1C7.A03(((C30297EHc) this.A00).A00, (AnonymousClass473) this.A01, 65744)).A03(collectionM410of);
                return collectionM410of;
            case 1:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                if (immutableCollection != null) {
                    int size = immutableCollection.size();
                    ImmutableCollection immutableCollection2 = (ImmutableCollection) this.A01;
                    if (size != immutableCollection2.size()) {
                        ImmutableMap.Builder builderBuilderWithExpectedSize = ImmutableMap.builderWithExpectedSize(immutableCollection.size());
                        C4GG it = immutableCollection.iterator();
                        while (it.hasNext()) {
                            User userA0Z = C18N.A0Z(it);
                            builderBuilderWithExpectedSize.put(userA0Z.A0n, userA0Z);
                        }
                        ImmutableMap immutableMapBuild = builderBuilderWithExpectedSize.build();
                        builder = ImmutableList.builder();
                        C4GG it2 = immutableCollection2.iterator();
                        while (it2.hasNext()) {
                            UserKey userKey = (UserKey) it2.next();
                            Optional optionalFromNullable = Optional.fromNullable(immutableMapBuild.get(userKey));
                            if (!optionalFromNullable.isPresent()) {
                                optionalFromNullable = ((C34337GIt) this.A00).A02.BQX(userKey);
                            }
                            if (optionalFromNullable.isPresent()) {
                                builder.add(optionalFromNullable.get());
                            }
                        }
                        break;
                    } else {
                        return immutableCollection;
                    }
                } else {
                    return ImmutableList.m410of();
                }
            case 2:
                C34646Gcy c34646Gcy = (C34646Gcy) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                ImmutableCollection immutableCollection3 = (ImmutableCollection) obj;
                CallerContext callerContext = C34646Gcy.A03;
                InterfaceC76673fl interfaceC76673fl = c34646Gcy.A01;
                C31481Sx c31481Sx = (C31481Sx) AbstractC272018e.A09(interfaceC76673fl, 68485);
                C24750yX.A0G(fbUserSession, 0);
                C33998Fze c33998Fze = (C33998Fze) C273418w.A0D(c31481Sx.A00);
                InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                C0M4 c0m4 = c33998Fze.A00.A00;
                c0m4.get();
                C28061Ce c28061CeA03 = C28061Ce.A01.A03(C64I.A02, ((FbUserSessionImpl) fbUserSession).A00);
                C1DO c1do = C1DO.A07;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                boolean zAcD = mobileConfigUnsafeContext.AcD(c1do, 36316448159247470L);
                boolean zAcD2 = mobileConfigUnsafeContext.AcD(c1do, 36316448160164975L);
                C1BN.A09();
                if (C273418w.A0B(((C64I) c0m4.get()).A00).BMb(c28061CeA03) != null) {
                    FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C273418w.A0D(((C64I) c0m4.get()).A00);
                    if (!zAcD2) {
                        break;
                    } else {
                        C48c c48cEdit = fbSharedPreferences.edit();
                        c48cEdit.Co4(c28061CeA03);
                        c48cEdit.commit();
                        return immutableCollection3;
                    }
                } else {
                    if (zAcD) {
                        C18P.A14(((C64I) c0m4.get()).A00.A00, c28061CeA03, true);
                        builder = ImmutableList.builder();
                        C112695Px c112695Px = (C112695Px) AbstractC272018e.A09(interfaceC76673fl, 82912);
                        C4GG it3 = immutableCollection3.iterator();
                        while (it3.hasNext()) {
                            ThreadSummary threadSummaryA03 = c112695Px.A03(fbUserSession, C18N.A0M(it3));
                            if (threadSummaryA03 != null) {
                                builder.add((Object) threadSummaryA03);
                            }
                        }
                        break;
                    }
                    return immutableCollection3;
                }
            case 3:
                C36171hI c36171hIA00 = AnonymousClass649.A00((FbUserSession) this.A01, C34068G3d.A04, ((C34068G3d) this.A00).A01, EnumC36231hP.A0B, null, (ImmutableList) obj);
                return new EK1(c36171hIA00.A00, c36171hIA00.A02);
            case 4:
                C34068G3d c34068G3d = (C34068G3d) this.A00;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                builder = ImmutableList.builder();
                InterfaceC76673fl interfaceC76673fl2 = c34068G3d.A00;
                Integer num = C1C7.A00;
                C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl2, anonymousClass473, 16783);
                C4GG it4 = ((ImmutableCollection) obj).iterator();
                while (it4.hasNext()) {
                    ThreadSummary threadSummary = (ThreadSummary) it4.next();
                    ImmutableList immutableListA00 = ((C51222Ok) c29931Lm.get()).A00(threadSummary);
                    if (!immutableListA00.isEmpty()) {
                        builder.add((Object) new GroupPresenceInfo(threadSummary, immutableListA00));
                    }
                }
                break;
            case 5:
                C30601EVp c30601EVp = (C30601EVp) this.A00;
                if (!c30601EVp.A0N.contains(obj)) {
                    Set set = c30601EVp.A0O;
                    InterfaceC36419HRz interfaceC36419HRz = (InterfaceC36419HRz) this.A01;
                    C24750yX.A0G(interfaceC36419HRz, 0);
                    z = set.contains((!(interfaceC36419HRz instanceof EYC) || (eyc = (EYC) interfaceC36419HRz) == null || (user = eyc.A06) == null) ? null : user.A0n);
                }
                return Boolean.valueOf(z);
            case 6:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                Preconditions.checkNotNull(abstractC1519679d);
                C32750Far c32750Far = (C32750Far) this.A00;
                SearchUserParams searchUserParams = (SearchUserParams) this.A01;
                ImmutableSet immutableSet = searchUserParams.A01;
                boolean zA1Z = C18O.A1Z(immutableSet, 0);
                boolean zA1Z2 = C18O.A1Z(immutableSet, 2);
                boolean zA1Z3 = C18O.A1Z(immutableSet, 1);
                boolean zContains = immutableSet.contains(AbstractC165607oQ.A11());
                ImmutableList immutableListM410of = ImmutableList.m410of();
                Object obj3 = abstractC1519679d.A03;
                if (obj3 != null && (ht4A0J = C18N.A0J((HT4) obj3, C58462jc.class, 269348155, -61678789)) != null && (c58462jcA0K = C18N.A0K(ht4A0J, 1252597855, -1725173366)) != null) {
                    immutableListM410of = c58462jcA0K.A1K(96356950, 426380630);
                }
                ImmutableList immutableListBuild4 = null;
                ImmutableList.Builder builder2 = zA1Z ? ImmutableList.builder() : null;
                ImmutableList.Builder builder3 = zA1Z2 ? ImmutableList.builder() : null;
                ImmutableList.Builder builder4 = zA1Z3 ? ImmutableList.builder() : null;
                ImmutableList.Builder builder5 = zContains ? ImmutableList.builder() : null;
                C4GG it5 = immutableListM410of.iterator();
                while (it5.hasNext()) {
                    C31687Eqo c31687Eqo = (C31687Eqo) AbstractC93734aB.A0V(it5).A0T(C31687Eqo.class, -216695744);
                    if (c31687Eqo != null && c31687Eqo.A0m() != null) {
                        User userA05 = ((GS4) C1C7.A02(c32750Far.A00, c32750Far.A01, 99278)).A05(c31687Eqo);
                        if (zA1Z && EnumC121675o9.ARE_FRIENDS.equals(c31687Eqo.A0h(EnumC121675o9.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -617021961))) {
                            Preconditions.checkNotNull(builder2);
                            builder2.add((Object) userA05);
                        } else if (zA1Z2 && (c31702Er3A00 = C31687Eqo.A00(c31687Eqo)) != null && c31702Er3A00.A0g(EnumC28091Ch.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) == EnumC28091Ch.NOT_FOREIGN) {
                            Preconditions.checkNotNull(builder3);
                            builder3.add((Object) userA05);
                        } else if (zA1Z3 && (treeJNIA0L = c31687Eqo.A0L(1003689066, C58462jc.class, -780148978)) != null && AbstractC22354AkF.A01(treeJNIA0L) > 0) {
                            Preconditions.checkNotNull(builder4);
                            builder4.add((Object) userA05);
                        } else if (zContains) {
                            Preconditions.checkNotNull(builder5);
                            builder5.add((Object) userA05);
                        }
                    }
                }
                String str = searchUserParams.A02;
                if (zA1Z) {
                    Preconditions.checkNotNull(builder2);
                    immutableListBuild = builder2.build();
                } else {
                    immutableListBuild = null;
                }
                if (zA1Z2) {
                    Preconditions.checkNotNull(builder3);
                    immutableListBuild2 = builder3.build();
                } else {
                    immutableListBuild2 = null;
                }
                if (zA1Z3) {
                    Preconditions.checkNotNull(builder4);
                    immutableListBuild3 = builder4.build();
                } else {
                    immutableListBuild3 = null;
                }
                if (zContains) {
                    Preconditions.checkNotNull(builder5);
                    immutableListBuild4 = builder5.build();
                }
                SearchUserResult searchUserResult = new SearchUserResult();
                searchUserResult.A01 = immutableListBuild;
                searchUserResult.A00 = immutableListBuild2;
                searchUserResult.A02 = immutableListBuild3;
                searchUserResult.A03 = immutableListBuild4;
                searchUserResult.A04 = str;
                return searchUserResult;
            case 7:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                Preconditions.checkNotNull(abstractC1519679d2);
                ImmutableList immutableListM410of2 = ImmutableList.m410of();
                Object obj4 = abstractC1519679d2.A03;
                if (obj4 != null && (ht4A0J2 = C18N.A0J((HT4) obj4, C58462jc.class, 269348155, -61678789)) != null && (c58462jcA0K3 = C18N.A0K(ht4A0J2, 1252597855, -1725173366)) != null && (immutableListA1K = c58462jcA0K3.A1K(96356950, 426380630)) != null) {
                    immutableListM410of2 = immutableListA1K;
                }
                builder = ImmutableList.builder();
                C4GG it6 = immutableListM410of2.iterator();
                while (it6.hasNext()) {
                    C31687Eqo c31687Eqo2 = (C31687Eqo) AbstractC93734aB.A0V(it6).A0T(C31687Eqo.class, -216695744);
                    if (c31687Eqo2 != null && (strA0m = c31687Eqo2.A0m()) != null && (c58462jcA0K2 = C18N.A0K(c31687Eqo2, -1058332932, 1679342960)) != null && c31687Eqo2.getBooleanValue(837536860) && c31687Eqo2.getBooleanValue(908917545) && c31687Eqo2.getBooleanValue(-1330864416)) {
                        C1CP c1cpA0g = AbstractC22352AkD.A0g();
                        c1cpA0g.A04(strA0m);
                        c1cpA0g.A0S = new Name(null, null, c31687Eqo2.A0l());
                        c1cpA0g.A1O = c31687Eqo2.A0t(-265713450);
                        c1cpA0g.A1U = c58462jcA0K2.A0n();
                        ECH.A1U(c1cpA0g, builder);
                    }
                }
                break;
            case 8:
                User user2 = (User) this.A01;
                InterfaceC36423HSd interfaceC36423HSd = (InterfaceC36423HSd) this.A00;
                return new GsP(AbstractC33352Fo7.A00(interfaceC36423HSd), (ThreadKey) obj, user2, EG7.A00(interfaceC36423HSd).loggingName);
            case 9:
                C109215Aq c109215AqA05 = C109205Ap.A05((C41681s6) this.A00);
                c109215AqA05.A2P((FbUserSession) this.A01);
                c109215AqA05.A2Q((InterfaceC162277iT) obj);
                return c109215AqA05.A2N();
            case 10:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (obj2 = abstractC1519679d3.A03) == null) {
                    return null;
                }
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                List list = (List) obj2;
                HashMap mapA0w = AnonymousClass001.A0w();
                if (list != null) {
                    Iterator it7 = list.iterator();
                    while (it7.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it7);
                        mapA0w.put(ht4A0V.A0m(), ht4A0V);
                    }
                }
                C4GG it8 = ((ImmutableCollection) this.A01).iterator();
                while (it8.hasNext()) {
                    User userA0Z2 = C18N.A0Z(it8);
                    HT4 ht4 = (HT4) mapA0w.get(userA0Z2.A17);
                    C1CP c1cpA0j = ECH.A0j(userA0Z2);
                    if (ht4 != null) {
                        c1cpA0j.A0S = new Name(ht4.A0t(-160985414), ht4.A0t(2013122196), ht4.A0l());
                        c1cpA0j.A1O = ht4.A0t(-265713450);
                        booleanValue = ht4.getBooleanValue(306587367);
                    } else {
                        booleanValue = true;
                    }
                    c1cpA0j.A1g = booleanValue;
                    User userA11 = ECF.A11(c1cpA0j);
                    if (booleanValue) {
                        builderA0x.add((Object) userA11);
                    } else {
                        builderA0x2.add((Object) userA11);
                    }
                }
                ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
                ECG.A1P(builderA0x, builderA0x3);
                return C1C4.A02(builderA0x3, builderA0x2.build());
            case 11:
                return ((C5VN) this.A00).A09((FbUserSession) this.A01, (MediaResource) obj);
            default:
                try {
                    String canonicalPath = ((File) this.A01).getCanonicalPath();
                    MediaScannerConnection.scanFile((Context) this.A00, new String[]{canonicalPath}, new String[]{MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(canonicalPath))}, null);
                    return null;
                } catch (IOException e) {
                    C18960nH.A0S("LocalMediaDownloader", e, "Failed to get filepath");
                    return null;
                }
        }
        return builder.build();
    }
}
