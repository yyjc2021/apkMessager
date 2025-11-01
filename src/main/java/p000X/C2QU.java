package p000X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayFrameDrawn;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayUnitViewModelReady;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.messaging.memories.model.MemoriesTrayPogModel;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayActiveNowListBottomsheetFragment;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayPogsGridBottomsheetFragment;
import com.facebook.messaging.montage.model.MontageBirthdayBucketPreview;
import com.facebook.messaging.montage.model.MontageBucketKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageNoteBucketPreview;
import com.facebook.messaging.montage.model.MontageSelfPogIGCrossPostBucketPreview;
import com.facebook.messaging.montage.model.MontageViewerContent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NoteTypeEnum;
import com.facebook.presence.api.model.NoteWithUserInfo;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.tray.events.OnInboxTrayInvisible;
import com.facebook.xapp.messaging.tray.events.OnInboxTrayVisible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import redex.C$StoreFenceHelper;

/* renamed from: X.2QU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2QU extends AbstractC63432tz {
    public static final C2QV A0B = (C2QV) C272118f.A01(68148);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public LifecycleOwner A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2QR A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44791xx A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C35751gX A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC881948z A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2QP A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC875945w A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C2QU() {
        super("FriendsInboxUnitComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int A05(ImmutableList immutableList, Integer num, String str) {
        User user;
        User user2;
        User user3;
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            String str2 = null;
            if (num == C0RG.A00) {
                MontageBucketPreview montageBucketPreview = ((MontageViewerContent) immutableList.get(i)).A01;
                if (C24750yX.areEqual(montageBucketPreview != null ? montageBucketPreview.A06.f3830id : null, str)) {
                    return i;
                }
            }
            if (num == C0RG.A0C) {
                MontageBirthdayBucketPreview montageBirthdayBucketPreview = ((MontageViewerContent) immutableList.get(i)).A00;
                if (C24750yX.areEqual((montageBirthdayBucketPreview == null || (user3 = montageBirthdayBucketPreview.A00) == null) ? null : user3.A17, str)) {
                    return i;
                }
            }
            if (num == C0RG.A01) {
                MontageNoteBucketPreview montageNoteBucketPreview = ((MontageViewerContent) immutableList.get(i)).A02;
                if (C24750yX.areEqual((montageNoteBucketPreview == null || (user2 = montageNoteBucketPreview.A01) == null) ? null : user2.A17, str)) {
                    return i;
                }
            }
            if (num == C0RG.A0N) {
                MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview = ((MontageViewerContent) immutableList.get(i)).A03;
                if (montageSelfPogIGCrossPostBucketPreview != null && (user = montageSelfPogIGCrossPostBucketPreview.A01) != null) {
                    str2 = user.A17;
                }
                if (C24750yX.areEqual(str2, str)) {
                    return i;
                }
            }
        }
        return -1;
    }

    public static final AbstractC89334Eq A06(C41681s6 c41681s6, @Prop final FbUserSession fbUserSession, @Prop C0X0 c0x0, @Prop MigColorScheme migColorScheme) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 3);
        C41121qz c41121qz = (C41121qz) C272118f.A01(83029);
        if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342990319789447L)) {
            if (!c41121qz.A01()) {
                return null;
            }
            final Context context = c41681s6.A0C;
            C24750yX.A0C(context);
            return new AbstractC89334Eq(fbUserSession, context) { // from class: X.2SG
                public final C273418w A00;
                public final FbUserSession A01;
                public final C2QP A02 = (C2QP) C272118f.A01(67500);

                {
                    this.A01 = fbUserSession;
                    this.A00 = C27791Ba.A00(context, 67428);
                }

                @Override // p000X.AbstractC89334Eq
                public void A06(RecyclerView recyclerView, int i) {
                    C24750yX.A0G(recyclerView, 0);
                    if (i == 0) {
                        AbstractC882949k abstractC882949k = recyclerView.A0K;
                        if (abstractC882949k != null) {
                            if (abstractC882949k instanceof LinearLayoutManager) {
                                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) abstractC882949k;
                                this.A02.A0C(this.A01, C18N.A0l(linearLayoutManager.A1r()), C18N.A0l(linearLayoutManager.A1t()));
                            } else {
                                C2QP c2qp = this.A02;
                                FbUserSession fbUserSession2 = this.A01;
                                Long lA0Z = C18O.A0Z();
                                c2qp.A0C(fbUserSession2, lA0Z, lA0Z);
                            }
                        }
                        C0M4 c0m4 = this.A00.A00;
                        ((C8B4) c0m4.get()).A01 = recyclerView.canScrollHorizontally(-1);
                        ((C8B4) c0m4.get()).A00 = new WeakReference(recyclerView);
                    }
                }
            };
        }
        Context context2 = c41681s6.A0C;
        C24750yX.A0C(context2);
        C27542Cx3 c27542Cx3A00 = D2X.A00(context2, c0x0, fbUserSession);
        C66022yr c66022yr = new C66022yr();
        c66022yr.A02 = c27542Cx3A00;
        c66022yr.A00 = fbUserSession;
        c66022yr.A01 = C27791Ba.A00(context2, 67428);
        c66022yr.A03 = (C2QP) C272118f.A01(67500);
        c66022yr.A04 = true;
        c66022yr.A05 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c66022yr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:203:0x0546, code lost:
    
        if (r2.A00 != false) goto L214;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0267, code lost:
    
        if (r14.A00 == false) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x09de  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x0ad0  */
    /* JADX WARN: Removed duplicated region for block: B:574:0x0900 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:580:0x08df A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C1GB A07(final C41681s6 c41681s6, @Prop final FbUserSession fbUserSession, @Prop final C0X0 c0x0, @Prop C35751gX c35751gX, @Prop final C44791xx c44791xx, @Prop final C2QP c2qp, @Prop final C2QR c2qr, @Prop final InterfaceC881948z interfaceC881948z, @Prop MigColorScheme migColorScheme, @Prop final boolean z, @Prop LifecycleOwner lifecycleOwner, AbstractC89334Eq abstractC89334Eq, C2S7 c2s7, ImmutableList immutableList) {
        C2SI c2si;
        boolean z2;
        C2SJ c2sj;
        boolean z3;
        boolean z4;
        UserKey userKey;
        boolean z5;
        UserKey userKey2;
        User user;
        C78453ki c78453ki;
        User user2;
        User userA04;
        MontageBucketPreview montageBucketPreview;
        MontageBucketPreview montageBucketPreview2;
        MontageBucketPreview montageBucketPreview3;
        MontageBucketPreview montageBucketPreview4;
        ImmutableList immutableListSubList;
        ImmutableList immutableListSubList2;
        int iIntValue;
        NotePrompt notePrompt;
        User user3;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c35751gX, 3);
        C24750yX.A0G(c44791xx, 4);
        C24750yX.A0G(c2qp, 5);
        C24750yX.A0G(c2qr, 6);
        C24750yX.A0G(interfaceC881948z, 7);
        C24750yX.A0G(migColorScheme, 8);
        C24750yX.A0G(lifecycleOwner, 10);
        C24750yX.A0G(c2s7, 12);
        C24750yX.A0G(immutableList, 13);
        final C28371Dz c28371Dz = (C28371Dz) C272118f.A01(65729);
        C271918d c271918d = new C271918d(66000);
        final C2SH c2sh = (C2SH) C1C7.A01(null, null, fbUserSession, 67426);
        C271918d c271918d2 = new C271918d(68418);
        C271918d c271918d3 = new C271918d(67563);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        C27801Bb c27801Bb = new C27801Bb(context, 68416);
        C35801gd c35801gd = c35751gX.A01;
        C78063jw c78063jw = c35751gX.A00;
        C78073jx c78073jx = c35751gX.A02;
        ImmutableList immutableList2 = c35751gX.A07;
        ImmutableList immutableList3 = c35751gX.A04;
        ImmutableList immutableList4 = c35751gX.A05;
        C24750yX.A0G(immutableList2, 3);
        C24750yX.A0G(immutableList3, 4);
        C24750yX.A0G(immutableList4, 5);
        ArrayList<C78453ki> arrayList = new ArrayList();
        Iterator<E> it = immutableList3.iterator();
        while (it.hasNext()) {
            C78453ki c78453ki2 = (C78453ki) it.next();
            User userA042 = c78453ki2.A04();
            if ((userA042 != null ? userA042.A0X : null) != C1CR.A0D) {
                arrayList.add(c78453ki2);
            } else {
                C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "invalid_facebook_user_presence");
                if (c62112rgA00.isSampled()) {
                    c62112rgA00.Beo();
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (C78453ki c78453ki3 : arrayList) {
            if (c78453ki3.A09 || c78453ki3.A0A) {
                arrayList2.add(c78453ki3);
            }
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        C0M4 c0m4 = c2sh.A05.A00;
        c0m4.get();
        FbUserSession fbUserSession2 = c2sh.A00;
        if (C35791gc.A04(fbUserSession2) && c35801gd != null) {
            C2SI c2si2 = new C2SI();
            c2si2.A00 = 8;
            c2si2.A04 = c35801gd;
            builder.add((Object) new C2SJ(c2si2));
        }
        if (c78073jx == null) {
            if (c78063jw != null) {
                C3HK c3hk = (C3HK) c2sh.A03.A00.get();
                MemoriesTrayPogModel memoriesTrayPogModel = c78063jw.A00;
                if (memoriesTrayPogModel instanceof MemoriesTrayPogModel.Memory) {
                    ImmutableList immutableList5 = ((MemoriesTrayPogModel.Memory) memoriesTrayPogModel).A00;
                    if (!immutableList5.isEmpty()) {
                        int iIntValue2 = C36341hb.A00().intValue();
                        if (iIntValue2 != 0) {
                            if (iIntValue2 != 1) {
                                if (iIntValue2 != 2) {
                                    throw new C0zg();
                                }
                                long jAxM = D8K.A00((D8K) c3hk.A00.A00.get()).AxM(D8K.A02, 0L);
                                if (!(immutableList5 instanceof Collection) || !immutableList5.isEmpty()) {
                                    Iterator<E> it2 = immutableList5.iterator();
                                    while (it2.hasNext()) {
                                        if (((MemoryListItemModel) it2.next()).A01 == jAxM) {
                                            break;
                                        }
                                    }
                                }
                            } else if (!(immutableList5 instanceof Collection) || !immutableList5.isEmpty()) {
                                Iterator<E> it3 = immutableList5.iterator();
                                while (it3.hasNext()) {
                                    if (!C24750yX.areEqual(((MemoryListItemModel) it3.next()).A04, true)) {
                                    }
                                }
                            }
                        }
                        c2si = new C2SI();
                        c2si.A00 = 10;
                        c2si.A01 = c78063jw;
                    }
                } else {
                    if (!(memoriesTrayPogModel instanceof MemoriesTrayPogModel.Consent)) {
                        throw new C0zg();
                    }
                    MemoriesTrayPogModel.Consent consent = (MemoriesTrayPogModel.Consent) memoriesTrayPogModel;
                    int iIntValue3 = C36341hb.A00().intValue();
                    if (iIntValue3 != 0) {
                        if (iIntValue3 != 1) {
                            if (iIntValue3 != 2) {
                                throw new C0zg();
                            }
                        }
                    }
                    c2si = new C2SI();
                    c2si.A00 = 10;
                    c2si.A01 = c78063jw;
                }
                builder.add((Object) new C2SJ(c2si));
                break;
            }
        } else {
            c2sh.A09.A00.get();
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341792023912138L) && !c78073jx.A00.A01) {
                c2si = new C2SI();
                c2si.A00 = 13;
                c2si.A05 = c78073jx;
                builder.add((Object) new C2SJ(c2si));
                break;
            }
        }
        boolean zA07 = ((C31951Xi) C272118f.A01(83206)).A07();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!immutableList2.isEmpty()) {
            c0m4.get();
            if (C35791gc.A03(fbUserSession2)) {
                C4GG it4 = immutableList2.iterator();
                C24750yX.A0C(it4);
                while (it4.hasNext()) {
                    C78483kl c78483kl = (C78483kl) it4.next();
                    C24750yX.A0F(c78483kl);
                    C24750yX.A0G(c78483kl, 0);
                    C2SI c2si3 = new C2SI();
                    c2si3.A00 = 14;
                    c2si3.A03 = c78483kl;
                    C2SJ c2sj2 = new C2SJ(c2si3);
                    RankingLoggingItem rankingLoggingItem = c78483kl.A00;
                    linkedHashMap.put(c2sj2, Float.valueOf(rankingLoggingItem != null ? rankingLoggingItem.A00 : 0.0f));
                }
            }
        }
        if (zA07) {
            for (C78453ki c78453ki4 : arrayList) {
                C24750yX.A0G(c78453ki4, 0);
                C2SI c2si4 = new C2SI();
                c2si4.A00 = 0;
                c2si4.A02 = c78453ki4;
                C2SJ c2sj3 = new C2SJ(c2si4);
                RankingLoggingItem rankingLoggingItem2 = c78453ki4.A02;
                linkedHashMap.put(c2sj3, Float.valueOf(rankingLoggingItem2 != null ? rankingLoggingItem2.A00 : 0.0f));
            }
        }
        List listA0s = AbstractC12100Xa.A0s(linkedHashMap.entrySet(), new C62702se(4));
        ArrayList arrayList3 = new ArrayList(AnonymousClass177.A1Q(listA0s, 10));
        Iterator it5 = listA0s.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((Map.Entry) it5.next()).getKey());
        }
        ArrayList arrayListA0g = AbstractC12100Xa.A0g(arrayList3);
        Iterator it6 = arrayListA0g.iterator();
        int i = 0;
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            C78483kl c78483kl2 = ((C2SJ) it6.next()).A03;
            if (!C24750yX.areEqual((c78483kl2 == null || (notePrompt = c78483kl2.A01) == null || (user3 = notePrompt.A06) == null) ? null : user3.A17, ((FbUserSessionImpl) fbUserSession2).A00)) {
                i++;
            } else if (i > 2) {
                arrayListA0g.add(2, arrayListA0g.remove(i));
            }
        }
        builder.addAll(arrayListA0g);
        User user4 = (User) AbstractC272018e.A05(66265);
        if (user4 != null) {
            int i2 = user4.A0H;
            C0M4 c0m42 = c2sh.A02.A00;
            if (i2 < ((int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m42.get())).AxI(72621484596462228L))) {
                z2 = ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m42.get())).Ac4(72340009619689344L);
            }
        }
        if (!zA07 || arrayList.isEmpty() || z2) {
            ImmutableList.Builder builder2 = new ImmutableList.Builder();
            C4GG it7 = immutableList4.iterator();
            C24750yX.A0C(it7);
            while (it7.hasNext()) {
                C56512ft c56512ft = (C56512ft) it7.next();
                if (c56512ft.A03.A0X != C1CR.A0D) {
                    C2SI c2si5 = new C2SI();
                    c2si5.A00 = 6;
                    c2si5.A06 = c56512ft;
                    builder2.add((Object) new C2SJ(c2si5));
                } else {
                    C62112rg c62112rgA002 = C1NF.A00((C1NF) AbstractC187008qz.A00(), C1OD.A02, "invalid_facebook_user_presence");
                    if (c62112rgA002.isSampled()) {
                        c62112rgA002.Beo();
                    }
                }
            }
            builder.addAll(builder2.build());
        }
        if (c78073jx == null) {
            if (c78063jw != null) {
                C3HK c3hk2 = (C3HK) c2sh.A03.A00.get();
                MemoriesTrayPogModel memoriesTrayPogModel2 = c78063jw.A00;
                if (memoriesTrayPogModel2 instanceof MemoriesTrayPogModel.Memory) {
                    ImmutableList immutableList6 = ((MemoriesTrayPogModel.Memory) memoriesTrayPogModel2).A00;
                    if (!immutableList6.isEmpty() && (iIntValue = C36341hb.A00().intValue()) != 0) {
                        if (iIntValue == 1) {
                            if (!(immutableList6 instanceof Collection) || !immutableList6.isEmpty()) {
                                Iterator<E> it8 = immutableList6.iterator();
                                while (it8.hasNext()) {
                                    if (!C24750yX.areEqual(((MemoryListItemModel) it8.next()).A04, true)) {
                                        break;
                                    }
                                }
                            }
                            C2SI c2si6 = new C2SI();
                            c2si6.A00 = 10;
                            c2si6.A01 = c78063jw;
                            c2sj = new C2SJ(c2si6);
                        } else {
                            if (iIntValue != 2) {
                                throw new C0zg();
                            }
                            long jAxM2 = D8K.A00((D8K) c3hk2.A00.A00.get()).AxM(D8K.A02, 0L);
                            if (!(immutableList6 instanceof Collection) || !immutableList6.isEmpty()) {
                                Iterator<E> it9 = immutableList6.iterator();
                                while (it9.hasNext()) {
                                    if (((MemoryListItemModel) it9.next()).A01 == jAxM2) {
                                        C2SI c2si62 = new C2SI();
                                        c2si62.A00 = 10;
                                        c2si62.A01 = c78063jw;
                                        c2sj = new C2SJ(c2si62);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (!(memoriesTrayPogModel2 instanceof MemoriesTrayPogModel.Consent)) {
                        throw new C0zg();
                    }
                    MemoriesTrayPogModel.Consent consent2 = (MemoriesTrayPogModel.Consent) memoriesTrayPogModel2;
                    int iIntValue4 = C36341hb.A00().intValue();
                    if (iIntValue4 != 0) {
                        if (iIntValue4 != 1) {
                            if (iIntValue4 != 2) {
                                throw new C0zg();
                            }
                        }
                    }
                }
                builder.add((Object) c2sj);
                break;
            }
        } else {
            c2sh.A09.A00.get();
            if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341792023912138L) && c78073jx.A00.A01) {
                C2SI c2si7 = new C2SI();
                c2si7.A00 = 13;
                c2si7.A05 = c78073jx;
                c2sj = new C2SJ(c2si7);
                builder.add((Object) c2sj);
                break;
            }
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        C0M4 c0m43 = c2sh.A02.A00;
        C31991Xn c31991Xn = (C31991Xn) c0m43.get();
        boolean z6 = false;
        if ((arrayList2.size() >= ((int) ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).AxI(72621484596920982L))) && ((int) ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn)).AxI(72621484596986519L)) == 2) {
            z6 = true;
        }
        if (z6) {
            z3 = false;
        } else {
            C31991Xn c31991Xn2 = (C31991Xn) c0m43.get();
            z3 = false;
            if ((immutableListBuild.size() >= ((int) ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn2)).AxI(72621484596855445L))) && ((int) ((MobileConfigUnsafeContext) C31991Xn.A01(c31991Xn2)).AxI(72621484596986519L)) == 1) {
                z3 = true;
            }
        }
        boolean zAc4 = ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m43.get())).Ac4(72340009621852053L);
        int iAxI = (int) ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c0m43.get())).AxI(72621484597052056L);
        if (iAxI > 1) {
            if (z6) {
                immutableListSubList = immutableListBuild;
            } else if (z3) {
                immutableListSubList = immutableListBuild.subList(0, iAxI);
                C24750yX.A0C(immutableListSubList);
            }
            arrayList4.addAll(immutableListSubList);
            if (z3 && zAc4) {
                immutableListSubList2 = immutableListBuild;
            } else {
                immutableListSubList2 = immutableListBuild.subList(iAxI, immutableListBuild.size());
                C24750yX.A0C(immutableListSubList2);
            }
            arrayList5.addAll(immutableListSubList2);
        }
        Lock lockWriteLock = c2sh.A0C.writeLock();
        C24750yX.A0F(lockWriteLock);
        lockWriteLock.lock();
        try {
            List list = c2sh.A0A;
            list.clear();
            ImmutableList.Builder builder3 = ImmutableList.builder();
            HashSet hashSet = new HashSet();
            C4GG it10 = immutableListBuild.iterator();
            C24750yX.A0C(it10);
            while (it10.hasNext()) {
                C2SJ c2sj4 = (C2SJ) it10.next();
                C78453ki c78453ki5 = c2sj4.A02;
                if (c78453ki5 != null && (montageBucketPreview4 = c78453ki5.A06) != null) {
                    builder3.add((Object) montageBucketPreview4);
                    hashSet.add(montageBucketPreview4.A06);
                }
                C56512ft c56512ft2 = c2sj4.A06;
                if (c56512ft2 != null && (montageBucketPreview3 = c56512ft2.A01) != null) {
                    builder3.add((Object) montageBucketPreview3);
                    hashSet.add(montageBucketPreview3.A06);
                }
                C35801gd c35801gd2 = c2sj4.A04;
                if (c35801gd2 != null && (montageBucketPreview2 = c35801gd2.A01) != null) {
                    builder3.add((Object) montageBucketPreview2);
                    hashSet.add(montageBucketPreview2.A06);
                }
            }
            ImmutableList immutableListBuild2 = builder3.build();
            C24750yX.A0C(immutableListBuild2);
            list.addAll(immutableListBuild2);
            List list2 = c2sh.A0B;
            list2.clear();
            ImmutableList.Builder builder4 = ImmutableList.builder();
            C4GG it11 = immutableListBuild.iterator();
            C24750yX.A0C(it11);
            while (it11.hasNext()) {
                C2SJ c2sj5 = (C2SJ) it11.next();
                C35801gd c35801gd3 = c2sj5.A04;
                if (c35801gd3 != null && (montageBucketPreview = c35801gd3.A01) != null) {
                    builder4.add((Object) new MontageViewerContent(null, montageBucketPreview, null, null));
                }
                C78453ki c78453ki6 = c2sj5.A02;
                if (c78453ki6 != null) {
                    Note noteA03 = c78453ki6.A03();
                    User userA043 = c78453ki6.A04();
                    MontageBucketPreview montageBucketPreview5 = c78453ki6.A06;
                    if (montageBucketPreview5 != null && montageBucketPreview5.A0C && userA043 != null) {
                        String strA00 = userA043.A0a.A00();
                        C24750yX.A0C(strA00);
                        builder4.add((Object) new MontageViewerContent(new MontageBirthdayBucketPreview(userA043, strA00, null), null, null, null));
                    }
                    if (noteA03 != null && userA043 != null) {
                        EnumC51172Oe enumC51172OeBJY = c78453ki6.A08.BJY();
                        C24750yX.A0C(enumC51172OeBJY);
                        boolean z7 = false;
                        if (montageBucketPreview5 != null) {
                            AbstractC272018e.A05(68042);
                            z7 = true;
                        }
                        builder4.add((Object) new MontageViewerContent(null, null, new MontageNoteBucketPreview(noteA03, userA043, enumC51172OeBJY, z7), null));
                    }
                    if (montageBucketPreview5 != null && ((int) montageBucketPreview5.A03.A00) != 0) {
                        builder4.add((Object) new MontageViewerContent(null, montageBucketPreview5, null, null));
                    }
                }
                C56512ft c56512ft3 = c2sj5.A06;
                if (c56512ft3 != null) {
                    Note note = c56512ft3.A02;
                    User user5 = c56512ft3.A03;
                    MontageBucketPreview montageBucketPreview6 = c56512ft3.A01;
                    if (montageBucketPreview6 != null && montageBucketPreview6.A0C) {
                        String strA002 = user5.A0a.A00();
                        C24750yX.A0C(strA002);
                        builder4.add((Object) new MontageViewerContent(new MontageBirthdayBucketPreview(user5, strA002, null), null, null, null));
                    }
                    if (note != null) {
                        EnumC51172Oe enumC51172Oe = EnumC51172Oe.A0T;
                        boolean z8 = false;
                        if (montageBucketPreview6 != null) {
                            AbstractC272018e.A05(68042);
                            z8 = true;
                        }
                        builder4.add((Object) new MontageViewerContent(null, null, new MontageNoteBucketPreview(note, user5, enumC51172Oe, z8), null));
                    }
                    if (montageBucketPreview6 != null && ((int) montageBucketPreview6.A03.A00) != 0) {
                        builder4.add((Object) new MontageViewerContent(null, montageBucketPreview6, null, null));
                    }
                }
            }
            ImmutableList immutableListBuild3 = builder4.build();
            C24750yX.A0C(immutableListBuild3);
            list2.addAll(immutableListBuild3);
            lockWriteLock.unlock();
            C0M4 c0m44 = c2sh.A06.A00;
            if (((C35991gy) c0m44.get()).A00()) {
                C4GG it12 = immutableListBuild.iterator();
                C24750yX.A0C(it12);
                int i3 = 0;
                while (it12.hasNext()) {
                    if (((C2SJ) it12.next()).A00 == 0) {
                        i3++;
                    }
                }
                if (((C35991gy) c0m44.get()).A00()) {
                    C58502jj c58502jj = (C58502jj) c2sh.A01.A00.get();
                    synchronized (c58502jj.A03) {
                        c58502jj.A00 = i3;
                    }
                }
                c2sh.A01.A00.get();
            }
            if (((MobileConfigUnsafeContext) ((C36251hR) c2sh.A08.A00.get()).A00).Ac4(36322959329742382L)) {
                C4GG it13 = immutableListBuild.iterator();
                C24750yX.A0C(it13);
                while (it13.hasNext()) {
                    C2SJ c2sj6 = (C2SJ) it13.next();
                    C78453ki c78453ki7 = c2sj6.A02;
                    if (c78453ki7 != null && c78453ki7.A03() != null && (userA04 = c78453ki7.A04()) != null) {
                        ((CXF) c2sh.A04.A00.get()).A00(userA04);
                    }
                    C56512ft c56512ft4 = c2sj6.A06;
                    if (c56512ft4 != null && c56512ft4.A02 != null && (user2 = c56512ft4.A03) != null) {
                        ((CXF) c2sh.A04.A00.get()).A00(user2);
                    }
                }
            }
            InterfaceC875945w interfaceC875945wA00 = C1ON.A00();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            C4GG it14 = immutableListBuild.iterator();
            C24750yX.A0C(it14);
            while (it14.hasNext()) {
                Integer numValueOf = Integer.valueOf(((C2SJ) it14.next()).A00);
                Number number = (Number) linkedHashMap2.get(numValueOf);
                linkedHashMap2.put(numValueOf, Integer.valueOf((number != null ? number.intValue() : 0) + 1));
            }
            String strA0O = AbstractC10760Rg.A0O(AbstractC12100Xa.A0b(", ", "", "", AbstractC12100Xa.A0s(linkedHashMap2.entrySet(), new C62702se(3)), C2SK.A00, -1), '{', '}');
            C24750yX.A0G(strA0O, 0);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap4.put("inbox_tray_unit_view_model_types_size", strA0O);
            interfaceC875945wA00.Cjl(new OnInboxTrayUnitViewModelReady("inbox_tray/render_data_ready", "", linkedHashMap3, linkedHashMap4, linkedHashMap5, AwakeTimeSinceBootClock.INSTANCE.now()));
            C2SM c2sm = (C2SM) c2sh.A07.A00.get();
            String string = immutableListBuild.toString();
            synchronized (c2sm) {
                c2sm.A01 = string;
            }
            if (iAxI > 1) {
                if (z6) {
                    ArrayList arrayList6 = new ArrayList();
                    int i4 = 0;
                    for (Object obj : arrayList2) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            AbstractC16250gj.A1L();
                            throw C0RU.createAndThrow();
                        }
                        User userA044 = ((C78453ki) obj).A04();
                        if (userA044 != null && (userKey = userA044.A0n) != null && i4 > iAxI) {
                            arrayList6.add(userKey);
                        }
                        i4 = i5;
                    }
                    StaticUnitConfig staticUnitConfig = C2SH.A0D;
                    C24750yX.A0G(staticUnitConfig, 1);
                    C78463kj c78463kj = new C78463kj(null, staticUnitConfig);
                    c78463kj.A02 = arrayList6;
                    c78463kj.A01 = arrayList2;
                    c78463kj.A00 = iAxI;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C2SI c2si8 = new C2SI();
                    c2si8.A00 = 15;
                    c2si8.A07 = c78463kj;
                    arrayList4.add(iAxI, new C2SJ(c2si8));
                } else if (z3) {
                    Iterator it15 = arrayList5.iterator();
                    while (it15.hasNext()) {
                        C2SJ c2sj7 = (C2SJ) it15.next();
                        if (c2sj7.A00 == 0 && (c78453ki = c2sj7.A02) != null && c78453ki.A04() != null && (c78453ki.A09 || c78453ki.A0A)) {
                            z5 = true;
                            break;
                        }
                    }
                    z5 = false;
                    ArrayList arrayList7 = new ArrayList(AnonymousClass177.A1Q(arrayList5, 10));
                    Iterator it16 = arrayList5.iterator();
                    while (it16.hasNext()) {
                        arrayList7.add(A08((C2SJ) it16.next()));
                    }
                    List<C48U> listA0j = AbstractC12100Xa.A0j(arrayList7);
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it17 = arrayList5.iterator();
                    while (it17.hasNext()) {
                        C2SJ c2sj8 = (C2SJ) it17.next();
                        C48U c48uA08 = A08(c2sj8);
                        if (c48uA08 != null) {
                            arrayList8.add(new C03R(c48uA08, Integer.valueOf(c2sj8.A00)));
                        }
                    }
                    Map mapA08 = C05A.A08(arrayList8);
                    ArrayList arrayList9 = new ArrayList();
                    for (C48U c48u : listA0j) {
                        if (c48u instanceof C78453ki) {
                            C24750yX.A0K(c48u, "null cannot be cast to non-null type com.facebook.messaging.montage.inboxunit.activenow.model.FriendsInboxUnitActiveNowItem");
                            User userA045 = ((C78453ki) c48u).A04();
                            if (userA045 != null) {
                                userKey2 = userA045.A0n;
                                if (userKey2 == null) {
                                    arrayList9.add(userKey2);
                                }
                            }
                        } else {
                            if (c48u instanceof C78483kl) {
                                C24750yX.A0K(c48u, "null cannot be cast to non-null type com.facebook.messaging.montage.inboxunit.activenow.model.InboxNotePromptItem");
                                user = ((C78483kl) c48u).A01.A06;
                            } else if (c48u instanceof C56512ft) {
                                C24750yX.A0K(c48u, "null cannot be cast to non-null type com.facebook.messaging.rtc.meetups.speakeasy.inboxunit.model.InboxCloseConnectionItem");
                                user = ((C56512ft) c48u).A03;
                            }
                            userKey2 = user.A0n;
                            if (userKey2 == null) {
                            }
                        }
                    }
                    StaticUnitConfig staticUnitConfig2 = C2SH.A0D;
                    C24750yX.A0G(staticUnitConfig2, 1);
                    C78473kk c78473kk = new C78473kk(null, staticUnitConfig2);
                    c78473kk.A01 = arrayList9;
                    c78473kk.A03 = z5;
                    c78473kk.A02 = mapA08;
                    c78473kk.A00 = iAxI;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C2SI c2si9 = new C2SI();
                    c2si9.A00 = 16;
                    c2si9.A08 = c78473kk;
                    arrayList4.add(new C2SJ(c2si9));
                }
                ImmutableList.Builder builder5 = new ImmutableList.Builder();
                builder5.addAll(arrayList4);
                immutableListBuild = builder5.build();
                C24750yX.A0F(immutableListBuild);
            }
            boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342990319789447L);
            if (!immutableListBuild.isEmpty()) {
                c271918d3.get();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321146853475669L)) {
                    if (!zAc42) {
                        return new C479929i();
                    }
                }
            }
            int size = immutableListBuild.size();
            int i6 = 0;
            for (int i7 = 0; i7 < size; i7++) {
                C2SJ c2sj9 = (C2SJ) immutableListBuild.get(i7);
                C24750yX.A0F(c2sj9);
                C48U c48uA082 = A08(c2sj9);
                if (c48uA082 != null) {
                    c48uA082.AxD().A02 = i7;
                    c48uA082.BTk(c35751gX.AxD().A01);
                    c48uA082.BTp(c35751gX.AxD().A03);
                    if (c2sj9.A02 != null) {
                        c48uA082.AxD().A00 = i6;
                        i6++;
                    }
                }
            }
            final InterfaceC90114Ij interfaceC90114Ij = new InterfaceC90114Ij() { // from class: X.2SP
                @Override // p000X.InterfaceC90114Ij
                public void Bvt(C56512ft c56512ft5) throws NumberFormatException {
                    c2qr.A0B(c56512ft5);
                }

                @Override // p000X.InterfaceC90114Ij
                public boolean Bvu(View view, C56512ft c56512ft5) {
                    User userA00;
                    C2QR c2qr2 = c2qr;
                    C3BJ c3bj = (C3BJ) C273418w.A0D(c2qr2.A08);
                    C0X0 c0x02 = c2qr2.A01;
                    Context context2 = c2qr2.A00;
                    FbUserSession fbUserSession3 = c2qr2.A03;
                    C24750yX.A0G(c0x02, 0);
                    C18O.A1M(context2, 1, fbUserSession3);
                    MontageBucketPreview montageBucketPreview7 = c56512ft5.A01;
                    if (montageBucketPreview7 == null || c56512ft5.A02 != null || (userA00 = ((C48332Ba) C1C7.A01(null, c3bj.A00.A00.A00, fbUserSession3, 65744)).A00(c56512ft5.A03.A0n)) == null) {
                        userA00 = c56512ft5.A03;
                    }
                    G7Y g7y = (G7Y) C28231Dh.A01(context2, 99564);
                    String str = userA00.A17;
                    C24750yX.A0C(str);
                    C2w4 c2w4 = C2w4.NONE;
                    Integer numValueOf2 = Integer.valueOf(c56512ft5.AxD().A02);
                    String strA003 = ECE.A00(169);
                    g7y.A01(c2w4, numValueOf2, str, strA003);
                    C273418w.A0G(c3bj.A01);
                    C34662GdG.A00(view, c2w4, fbUserSession3, C34244GEn.A00(context2, c0x02, null), c56512ft5, montageBucketPreview7, null, null, (MigColorScheme) C273418w.A0D(c3bj.A02), c56512ft5.A02, userA00, strA003, null, c56512ft5.AxD().A02);
                    return true;
                }

                @Override // p000X.InterfaceC90114Ij
                public void Bvv(C56512ft c56512ft5) {
                    C2QR.A05(null, EnumC81683qh.AN_TRAY, c2qr, c56512ft5);
                }

                @Override // p000X.InterfaceC90114Ij
                public void C96(final InterfaceC877646s interfaceC877646s, final Integer num, final String str) throws NumberFormatException {
                    C24750yX.A0G(num, 1);
                    if (num == C0RG.A0C) {
                        AbstractC272018e.A05(83294);
                        int i8 = ((AbstractC877946x) interfaceC877646s).AxD().A03;
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_inbox_tray_event");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A0C();
                            C81813qu c81813qu = new C81813qu();
                            c81813qu.A01(C2KN.A0C, "major_surface");
                            c81813qu.A01(C2KO.A0Z, "minor_surface");
                            c62112rgA0A.A7h(c81813qu, "surface");
                            C81783qr c81783qr = new C81783qr();
                            c81783qr.A01(C2KS.A13, "type");
                            C18O.A10(new C81793qs(), c81783qr, C18O.A0c(str));
                            C81773qq c81773qq = new C81773qq();
                            c81773qq.A06("absolute_position", C18N.A0l(i8));
                            c81783qr.A02(c81773qq, "ranking");
                            c62112rgA0A.A7h(c81783qr, "target");
                            c62112rgA0A.A7h(null, "action_context");
                            c62112rgA0A.Beo();
                        }
                    }
                    final FbUserSession fbUserSession3 = fbUserSession;
                    if (!C18N.A1X(C1CO.A03(), 72339361072546937L)) {
                        C24750yX.A0C(c41681s6.A0C);
                        C2QU.A0B(fbUserSession3, c2qr, interfaceC877646s, c2sh, num, str);
                        return;
                    }
                    final C40691qE c40691qE = (C40691qE) C272118f.A01(16691);
                    GA9 ga9 = (GA9) AbstractC272018e.A05(100037);
                    final C41681s6 c41681s62 = c41681s6;
                    final C2SH c2sh2 = c2sh;
                    final C2QR c2qr2 = c2qr;
                    ga9.A00(C41681s6.A00(c41681s62), c0x0, new L0J() { // from class: X.3R2
                        public static final String __redex_internal_original_name = "FriendsInboxUnitComponentSpec$onCreateLayout$itemListener$1$onInboxItemSharedViewerClick$listener$1";

                        @Override // p000X.L0J
                        public void Bt5() {
                        }

                        @Override // p000X.L0J
                        public void BxF(Object obj2) throws NumberFormatException {
                            C40691qE c40691qE2 = c40691qE;
                            FbUserSession fbUserSession4 = fbUserSession3;
                            c40691qE2.A01("free_messenger_my_day_interstitial");
                            C24750yX.A0C(c41681s62.A0C);
                            String str2 = str;
                            Integer num2 = num;
                            C2QU.A0B(fbUserSession4, c2qr2, interfaceC877646s, c2sh2, num2, str2);
                        }
                    });
                }

                @Override // p000X.InterfaceC90114Ij
                public void CFk(final InterfaceC877646s interfaceC877646s, final long j) throws NumberFormatException {
                    final FbUserSession fbUserSession3 = fbUserSession;
                    if (!C18N.A1X(C1CO.A03(), 72339361072546937L)) {
                        C24750yX.A0C(c41681s6.A0C);
                        C2QU.A0A(fbUserSession3, c2qr, interfaceC877646s, c2sh, j);
                        return;
                    }
                    final C40691qE c40691qE = (C40691qE) C272118f.A01(16691);
                    GA9 ga9 = (GA9) AbstractC272018e.A05(100037);
                    final C41681s6 c41681s62 = c41681s6;
                    final C2SH c2sh2 = c2sh;
                    final C2QR c2qr2 = c2qr;
                    ga9.A00(C41681s6.A00(c41681s62), c0x0, new L0J() { // from class: X.3R1
                        public static final String __redex_internal_original_name = "FriendsInboxUnitComponentSpec$onCreateLayout$itemListener$1$onMontageClicked$listener$1";

                        @Override // p000X.L0J
                        public void Bt5() {
                        }

                        @Override // p000X.L0J
                        public void BxF(Object obj2) throws NumberFormatException {
                            C40691qE c40691qE2 = c40691qE;
                            FbUserSession fbUserSession4 = fbUserSession3;
                            c40691qE2.A01("free_messenger_my_day_interstitial");
                            C24750yX.A0C(c41681s62.A0C);
                            long j2 = j;
                            C2QU.A0A(fbUserSession4, c2qr2, interfaceC877646s, c2sh2, j2);
                        }
                    });
                }
            };
            C4DP c4dp = new C4DP() { // from class: X.2SQ
                @Override // p000X.C4DP
                public void BwG(C78463kj c78463kj2) {
                    C24750yX.A0G(c78463kj2, 0);
                    C0X0 c0x02 = c0x0;
                    if (c0x02 != null) {
                        C2QR c2qr2 = c2qr;
                        InterfaceC881948z interfaceC881948z2 = interfaceC881948z;
                        C2QP c2qp2 = c2qp;
                        List list3 = c78463kj2.A01;
                        InboxTrayActiveNowListBottomsheetFragment inboxTrayActiveNowListBottomsheetFragment = new InboxTrayActiveNowListBottomsheetFragment();
                        inboxTrayActiveNowListBottomsheetFragment.A03 = list3;
                        inboxTrayActiveNowListBottomsheetFragment.A00 = c2qr2;
                        inboxTrayActiveNowListBottomsheetFragment.A01 = interfaceC881948z2;
                        inboxTrayActiveNowListBottomsheetFragment.A02 = c2qp2;
                        inboxTrayActiveNowListBottomsheetFragment.A0x(c0x02, "InboxTrayActiveNowListBottomsheetFragment");
                    }
                }

                @Override // p000X.C4DP
                public void BwI(C78473kk c78473kk2) {
                    C24750yX.A0G(c78473kk2, 0);
                    C0X0 c0x02 = c0x0;
                    if (c0x02 != null) {
                        InterfaceC90114Ij interfaceC90114Ij2 = interfaceC90114Ij;
                        InterfaceC881948z interfaceC881948z2 = interfaceC881948z;
                        InboxTrayPogsGridBottomsheetFragment.A05.A00(c0x02, c44791xx, interfaceC881948z2, interfaceC90114Ij2, c2qp, c78473kk2.A02);
                    }
                }
            };
            ((C2SR) c27801Bb.get()).A02(c2qr, interfaceC881948z, c35801gd, immutableList3, immutableList4);
            c271918d.get();
            c271918d2.get();
            C27542Cx3 c27542Cx3A00 = zAc42 ? D2X.A00(context, c0x0, fbUserSession) : null;
            C31991Xn c31991Xn3 = (C31991Xn) C272118f.A01(68262);
            C52082Sn c52082SnA00 = ((C2ST) C1C7.A01(null, null, fbUserSession, 67429)).A00();
            boolean zAc43 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342990319789447L);
            final boolean z9 = immutableListBuild.size() > 1 && AbstractC12100Xa.A0W(immutableListBuild) != null && ((C2SJ) AbstractC12100Xa.A0W(immutableListBuild)).A08 != null && ((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) C272118f.A01(68262))).Ac4(72340009621393299L);
            C2SJ c2sj10 = (C2SJ) AbstractC12100Xa.A0X(immutableListBuild);
            C78473kk c78473kk2 = c2sj10 != null ? c2sj10.A08 : null;
            boolean zA04 = C35791gc.A04(fbUserSession);
            if (!zA04) {
                z4 = zAc43 ? false : true;
            }
            String strA0Z = AbstractC10760Rg.A0Z("story_and_active_now_unit_", z4 ? "wrap_height" : "fixed_height");
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            C2SV c2sv = c2SdA05.A01;
            c2sv.A0V = false;
            c2SdA05.A29(strA0Z);
            c2SdA05.A2A("story_and_active_now_unit");
            EnumC44251wz enumC44251wz = z4 ? EnumC44251wz.A03 : EnumC44251wz.A04;
            C2SW c2sw = new C2SW();
            c2sw.A08 = false;
            c2sw.A01 = 0;
            c2sw.A02 = Integer.MIN_VALUE;
            C44241wy c44241wy = C44241wy.A0F;
            C24750yX.A0G(c44241wy, 1);
            c2sw.A07 = new C2SY(new C44241wy(c44241wy.A04, new InterfaceC78173k9() { // from class: X.2Sf
                @Override // p000X.InterfaceC78173k9
                public InterfaceC873444p AKm(C4Ln c4Ln) {
                    return new C81303q4(c28371Dz);
                }

                @Override // p000X.InterfaceC78173k9
                public boolean D98(C4Ln c4Ln, C4Ln c4Ln2) {
                    return false;
                }
            }, c44241wy.A06, enumC44251wz, c44241wy.A08, c44241wy.A09, 2.0f, 0, 0, 0, false, false, false, false, false), null, null, false, false);
            c2SdA05.A2Y(c2sw.ACS());
            c2SdA05.A2X(c52082SnA00);
            c2sv.A0W = false;
            c2SdA05.A2R(abstractC89334Eq);
            new C44101wk(c41681s6);
            C52022Sg c52022Sg = new C52022Sg();
            c52022Sg.A01 = fbUserSession;
            c52022Sg.A00 = lifecycleOwner;
            c52022Sg.A09 = immutableListBuild;
            c52022Sg.A02 = c44791xx;
            c52022Sg.A07 = c2qp;
            c52022Sg.A04 = interfaceC90114Ij;
            c52022Sg.A03 = interfaceC881948z;
            c52022Sg.A08 = migColorScheme;
            c52022Sg.A05 = c27542Cx3A00;
            c52022Sg.A06 = c4dp;
            c2SdA05.A2W(c52022Sg);
            c2SdA05.A0U(z ? 0.34f : 1.0f);
            c2sv.A0R = immutableList;
            if (z9 && c78473kk2 != null && c0x0 != null) {
                C66032ys c66032ys = new C66032ys();
                c66032ys.A01 = fbUserSession;
                c66032ys.A06 = c78473kk2;
                c66032ys.A00 = c0x0;
                c66032ys.A05 = interfaceC90114Ij;
                c66032ys.A04 = interfaceC881948z;
                c66032ys.A03 = c44791xx;
                c66032ys.A08 = c2qp;
                c66032ys.A02 = C27791Ba.A00(context, 67428);
                c66032ys.A07 = (C31991Xn) C272118f.A01(68262);
                c66032ys.A0G = -1;
                Integer num = C0RG.A01;
                c66032ys.A0C = AnonymousClass016.A00(num, new C29674DwT(c66032ys, 47));
                c66032ys.A0D = AnonymousClass016.A00(num, new C29674DwT(c66032ys, 48));
                c66032ys.A0B = AnonymousClass016.A00(num, new C29674DwT(c66032ys, 46));
                c66032ys.A09 = AnonymousClass016.A00(num, new C29674DwT(c66032ys, 44));
                c66032ys.A0A = AnonymousClass016.A00(num, new C29674DwT(c66032ys, 45));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c2SdA05.A2R(c66032ys);
            }
            c2sv.A0A = new InterfaceC88834Ce() { // from class: X.2Si
                @Override // p000X.InterfaceC88834Ce
                public boolean C9p(MotionEvent motionEvent, RecyclerView recyclerView) {
                    return z;
                }

                @Override // p000X.InterfaceC88834Ce
                public void CPg(boolean z10) {
                }

                @Override // p000X.InterfaceC88834Ce
                public void Cab(MotionEvent motionEvent, RecyclerView recyclerView) {
                }
            };
            if (AbstractC49292Ff.A00(context) && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323337286406285L)) {
                c2SdA05.A1p(C2H0.LTR);
            }
            C1GE c1ge = C1GE.A03;
            c2SdA05.A1l(c41681s6.A06(c1ge, C2QU.class, "FriendsInboxUnitComponent", null, 1706202311));
            c2SdA05.A1f(c41681s6.A06(c1ge, C2QU.class, "FriendsInboxUnitComponent", null, 1065496236));
            if (zAc43) {
                c2SdA05.A2Q(new C4CK() { // from class: X.2yp
                    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
                    @Override // p000X.C4CK
                    public void A06(Rect rect, View view, C43651vw c43651vw, RecyclerView recyclerView) {
                        ?? A0Q = C24750yX.A0Q(0, rect, view);
                        C18O.A1L(recyclerView, 2, c43651vw);
                        int iA00 = c43651vw.A00();
                        int iA04 = RecyclerView.A04(view);
                        if (iA04 == 0) {
                            rect.right = D24.A00;
                        } else {
                            rect.right = 0;
                        }
                        if (z9 || iA04 != iA00 - 1 || iA00 <= A0Q) {
                            return;
                        }
                        int measuredWidth = recyclerView.getMeasuredWidth();
                        View childAt = recyclerView.getChildAt(iA04);
                        if (childAt == null) {
                            childAt = recyclerView.getChildAt(2);
                        }
                        int iA002 = ((measuredWidth - ((c43651vw.A00() - 2) * childAt.getMeasuredWidth())) - ((int) ((recyclerView.getChildAt(0).getMeasuredWidth() * 0.25f) + D24.A00))) - recyclerView.getChildAt(A0Q == true ? 1 : 0).getMeasuredWidth();
                        if (iA002 > 0) {
                            rect.right = iA002;
                        }
                    }
                });
            }
            if (z9) {
                c2SdA05.A2Q(new C23192Ayk(c31991Xn3));
            }
            c2SdA05.A2Q(c2s7);
            if (zA04) {
                c2SdA05.A0a(AbstractC480629q.A05(context) ? 100 : 128);
            } else {
                c2SdA05.A0g(86.0f);
            }
            c2SdA05.A0q(100.0f);
            c2SdA05.A1s(AnonymousClass277.BOTTOM, EnumC45451zD.A04.A00());
            return c2SdA05.A2N();
        } catch (Throwable th) {
            lockWriteLock.unlock();
            throw th;
        }
    }

    public static final C48U A08(C2SJ c2sj) {
        C24750yX.A0G(c2sj, 0);
        switch (c2sj.A00) {
            case 0:
                return c2sj.A02;
            case 6:
                return c2sj.A06;
            case 8:
                return c2sj.A04;
            case 13:
                return c2sj.A05;
            case 14:
                return c2sj.A03;
            case 15:
                return c2sj.A07;
            case 16:
                return c2sj.A08;
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae A[PHI: r18
      0x00ae: PHI (r18v1 java.lang.Long) = (r18v0 java.lang.Long), (r18v3 java.lang.Long) binds: [B:47:0x00ab, B:42:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b4 A[PHI: r8
      0x00b4: PHI (r8v1 com.facebook.presence.api.model.NoteTypeEnum) = (r8v0 com.facebook.presence.api.model.NoteTypeEnum), (r8v5 com.facebook.presence.api.model.NoteTypeEnum) binds: [B:51:0x00b1, B:29:0x0072] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b8 A[PHI: r2 r8
      0x00b8: PHI (r2v3 java.lang.String) = (r2v2 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String) binds: [B:54:0x00b5, B:32:0x0078, B:34:0x007c] A[DONT_GENERATE, DONT_INLINE]
      0x00b8: PHI (r8v2 com.facebook.presence.api.model.NoteTypeEnum) = 
      (r8v1 com.facebook.presence.api.model.NoteTypeEnum)
      (r8v4 com.facebook.presence.api.model.NoteTypeEnum)
      (r8v4 com.facebook.presence.api.model.NoteTypeEnum)
     binds: [B:54:0x00b5, B:32:0x0078, B:34:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A09(FbUserSession fbUserSession, InterfaceC877646s interfaceC877646s) {
        NoteTypeEnum noteTypeEnum;
        String str;
        boolean z;
        Long lValueOf;
        Capabilities capabilities;
        Note note;
        Note note2;
        List list;
        Note note3;
        Note note4;
        if (interfaceC877646s instanceof C78453ki) {
            return AbstractC70513Li.A00(fbUserSession, (C78453ki) interfaceC877646s);
        }
        if (interfaceC877646s instanceof C56512ft) {
            return AbstractC70513Li.A01(fbUserSession, (C56512ft) interfaceC877646s);
        }
        if (!(interfaceC877646s instanceof C35801gd)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1D(interfaceC877646s, "Unsupported inbox unit item type: ", sbA0k);
            throw C18O.A0R(sbA0k);
        }
        C35801gd c35801gd = (C35801gd) interfaceC877646s;
        C24750yX.A0I(fbUserSession, c35801gd);
        String str2 = ((C48U) c35801gd).A00.A03;
        C24750yX.A0C(str2);
        Integer numValueOf = Integer.valueOf(c35801gd.AxD().A02);
        Integer numValueOf2 = Integer.valueOf(c35801gd.AxD().A00);
        MontageBucketPreview montageBucketPreview = c35801gd.A01;
        Integer numValueOf3 = Integer.valueOf(montageBucketPreview != null ? 2 : 15);
        NoteWithUserInfo noteWithUserInfo = c35801gd.A02;
        Long lValueOf2 = Long.valueOf((noteWithUserInfo == null || (note4 = noteWithUserInfo.A00) == null) ? -1L : note4.A05);
        Long lValueOf3 = Long.valueOf(montageBucketPreview != null ? montageBucketPreview.A04.A03 : -1L);
        if (noteWithUserInfo == null || (note3 = noteWithUserInfo.A00) == null) {
            noteTypeEnum = null;
            if (noteWithUserInfo == null) {
                str = null;
                if (noteWithUserInfo != null) {
                    Note note5 = noteWithUserInfo.A00;
                    z = (note5 != null || (list = note5.A0N) == null) ? false : !list.isEmpty();
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            if (noteWithUserInfo != null || (note2 = noteWithUserInfo.A00) == null) {
                lValueOf = null;
                if (noteWithUserInfo == null) {
                    capabilities = null;
                }
                return AbstractC70513Li.A02(fbUserSession, noteTypeEnum, capabilities, boolValueOf, null, numValueOf, numValueOf2, numValueOf3, -1L, lValueOf2, lValueOf3, lValueOf, "", str2, "none", str, null);
            }
            lValueOf = Long.valueOf(note2.A07);
            note = noteWithUserInfo.A00;
            if (note == null) {
                capabilities = note.A0F;
            }
            return AbstractC70513Li.A02(fbUserSession, noteTypeEnum, capabilities, boolValueOf, null, numValueOf, numValueOf2, numValueOf3, -1L, lValueOf2, lValueOf3, lValueOf, "", str2, "none", str, null);
        }
        noteTypeEnum = note3.A0C;
        Note note6 = noteWithUserInfo.A00;
        if (note6 != null) {
            str = note6.A0M;
        }
        Note note52 = noteWithUserInfo.A00;
        if (note52 != null) {
        }
        Boolean boolValueOf2 = Boolean.valueOf(z);
        if (noteWithUserInfo != null) {
            lValueOf = null;
            if (noteWithUserInfo == null) {
                note = noteWithUserInfo.A00;
                if (note == null) {
                }
            }
        }
        return AbstractC70513Li.A02(fbUserSession, noteTypeEnum, capabilities, boolValueOf2, null, numValueOf, numValueOf2, numValueOf3, -1L, lValueOf2, lValueOf3, lValueOf, "", str2, "none", str, null);
    }

    public static final void A0A(FbUserSession fbUserSession, C2QR c2qr, InterfaceC877646s interfaceC877646s, C2SH c2sh, long j) throws NumberFormatException {
        String str;
        ((TFA) AbstractC29061Hl.A06(fbUserSession, 163917)).A00();
        Lock lock = c2sh.A0C.readLock();
        C24750yX.A0F(lock);
        lock.lock();
        try {
            List list = c2sh.A0A;
            lock.unlock();
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
            C24750yX.A0F(immutableListCopyOf);
            C24750yX.A0G(immutableListCopyOf, 0);
            C30337EIt c30337EIt = (C30337EIt) C272118f.A01(101140);
            FbUserSession fbUserSession2 = c2qr.A03;
            C30337EIt.A00(c30337EIt).markerPoint(13248089, "start_play_queue");
            String str2 = interfaceC877646s.AxD().A0C;
            LinkedHashMap linkedHashMapA04 = C05A.A04(c2qr.A0Q);
            if (interfaceC877646s instanceof C35801gd) {
                linkedHashMapA04.put("item_type", "35");
                str = "story_self";
            } else {
                str = "story_friend";
            }
            c2qr.A0L.A04(interfaceC877646s.AxD(), str, linkedHashMapA04);
            FV2 fv2A00 = ((C3LE) AbstractC272018e.A05(100785)).A00(immutableListCopyOf, j);
            if (fv2A00.A01.isEmpty()) {
                C30337EIt.A00(c30337EIt).markerAnnotate(13248089, ECE.A00(571), "empty_play_queue");
                C30337EIt.A00(c30337EIt).markerEnd(13248089, (short) 3);
                C18960nH.A0E(ECE.A00(353), "marker_end_reason: fail empty_play_queue");
                return;
            }
            C0X0 c0x0 = c2qr.A01;
            if (c0x0.A0a("montage_viewer_fragment") == null) {
                C30337EIt.A00(c30337EIt).markerPoint(13248089, "launch_montage_viewer");
                C145666r4 c145666r4 = (C145666r4) C273418w.A0D(c2qr.A0D);
                EnumC143056mU enumC143056mU = EnumC143056mU.A05;
                C34365GKb c34365GKbA02 = c145666r4.A02(fbUserSession2, enumC143056mU);
                c34365GKbA02.A0L = fv2A00.A01;
                c34365GKbA02.A01 = fv2A00.A00;
                c34365GKbA02.A0G = str2 == null ? "" : str2;
                c34365GKbA02.A0A = C84p.A02(interfaceC877646s, A09(fbUserSession2, interfaceC877646s), "thread_list");
                c34365GKbA02.A0D = str2;
                C273418w.A0G(c2qr.A09);
                c34365GKbA02.A09 = GF9.A00(c2qr.A00, c2qr.A01, c2qr.A03, new C71773Rm(c2qr), enumC143056mU);
                c34365GKbA02.A02(c0x0);
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A0B(FbUserSession fbUserSession, C2QR c2qr, InterfaceC877646s interfaceC877646s, C2SH c2sh, Integer num, String str) throws NumberFormatException {
        String str2;
        ImmutableList.Builder builder;
        MontageViewerContent montageViewerContent;
        C68543Az c68543Az;
        ((TFA) AbstractC29061Hl.A06(fbUserSession, 163917)).A00();
        Lock lock = c2sh.A0C.readLock();
        C24750yX.A0F(lock);
        lock.lock();
        try {
            List list = c2sh.A0B;
            lock.unlock();
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
            Integer num2 = C0RG.A0C;
            C24750yX.A0F(immutableListCopyOf);
            C24750yX.A0H(immutableListCopyOf, 0, num);
            String str3 = interfaceC877646s.AxD().A0C;
            LinkedHashMap linkedHashMapA04 = C05A.A04(c2qr.A0Q);
            if (num == num2) {
                c2qr.A0L.A04(interfaceC877646s.AxD(), "birthday_spark", linkedHashMapA04);
                AbstractC272018e.A05(100785);
                C68543Az c68543Az2 = C3LE.A00;
                int size = immutableListCopyOf.size();
                int iA05 = A05(immutableListCopyOf, num, str);
                if (iA05 >= 0) {
                    Preconditions.checkPositionIndex(iA05, size);
                    MontageViewerContent montageViewerContent2 = (MontageViewerContent) immutableListCopyOf.get(iA05);
                    builder = ImmutableList.builder();
                    montageViewerContent = null;
                    for (int i = 0; i < size; i++) {
                        MontageViewerContent montageViewerContent3 = (MontageViewerContent) immutableListCopyOf.get(i);
                        builder.add((Object) montageViewerContent3);
                        MontageBucketPreview montageBucketPreview = montageViewerContent3.A01;
                        MontageBucketKey montageBucketKey = montageBucketPreview != null ? montageBucketPreview.A03 : null;
                        MontageBucketPreview montageBucketPreview2 = montageViewerContent2.A01;
                        MontageBucketKey montageBucketKey2 = montageBucketPreview2 != null ? montageBucketPreview2.A03 : null;
                        MontageBirthdayBucketPreview montageBirthdayBucketPreview = montageViewerContent3.A00;
                        User user = montageBirthdayBucketPreview != null ? montageBirthdayBucketPreview.A00 : null;
                        MontageBirthdayBucketPreview montageBirthdayBucketPreview2 = montageViewerContent2.A00;
                        User user2 = montageBirthdayBucketPreview2 != null ? montageBirthdayBucketPreview2.A00 : null;
                        if ((user != null && user2 != null && C24750yX.areEqual(user.A17, user2.A17)) || (montageBucketKey != null && montageBucketKey2 != null && montageBucketKey.equals(montageBucketKey2))) {
                            montageViewerContent = montageViewerContent3;
                        }
                    }
                    ImmutableList immutableListBuild = builder.build();
                    int iIndexOf = immutableListBuild.indexOf(montageViewerContent);
                    Preconditions.checkElementIndex(iIndexOf, immutableListBuild.size(), "Initial item missing from play queue");
                    c68543Az = new C68543Az();
                    c68543Az.A01 = immutableListBuild;
                    c68543Az.A00 = iIndexOf;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                c68543Az = C3LE.A00;
            } else {
                if (interfaceC877646s instanceof C35801gd) {
                    linkedHashMapA04.put("item_type", "35");
                    str2 = "story_self";
                } else {
                    str2 = "story_friend";
                }
                c2qr.A0L.A04(interfaceC877646s.AxD(), str2, linkedHashMapA04);
                AbstractC272018e.A05(100785);
                C68543Az c68543Az3 = C3LE.A00;
                int size2 = immutableListCopyOf.size();
                int iA052 = A05(immutableListCopyOf, num, str);
                if (iA052 >= 0) {
                    Preconditions.checkPositionIndex(iA052, size2);
                    MontageViewerContent montageViewerContent4 = (MontageViewerContent) immutableListCopyOf.get(iA052);
                    builder = ImmutableList.builder();
                    montageViewerContent = null;
                    for (int i2 = 0; i2 < size2; i2++) {
                        MontageViewerContent montageViewerContent5 = (MontageViewerContent) immutableListCopyOf.get(i2);
                        builder.add((Object) montageViewerContent5);
                        MontageBucketPreview montageBucketPreview3 = montageViewerContent5.A01;
                        MontageBucketKey montageBucketKey3 = montageBucketPreview3 != null ? montageBucketPreview3.A03 : null;
                        MontageBucketPreview montageBucketPreview4 = montageViewerContent4.A01;
                        MontageBucketKey montageBucketKey4 = montageBucketPreview4 != null ? montageBucketPreview4.A03 : null;
                        MontageNoteBucketPreview montageNoteBucketPreview = montageViewerContent5.A02;
                        User user3 = montageNoteBucketPreview != null ? montageNoteBucketPreview.A01 : null;
                        MontageNoteBucketPreview montageNoteBucketPreview2 = montageViewerContent4.A02;
                        User user4 = montageNoteBucketPreview2 != null ? montageNoteBucketPreview2.A01 : null;
                        MontageBirthdayBucketPreview montageBirthdayBucketPreview3 = montageViewerContent5.A00;
                        User user5 = montageBirthdayBucketPreview3 != null ? montageBirthdayBucketPreview3.A00 : null;
                        MontageBirthdayBucketPreview montageBirthdayBucketPreview4 = montageViewerContent4.A00;
                        User user6 = montageBirthdayBucketPreview4 != null ? montageBirthdayBucketPreview4.A00 : null;
                        MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview = montageViewerContent5.A03;
                        User user7 = montageSelfPogIGCrossPostBucketPreview != null ? montageSelfPogIGCrossPostBucketPreview.A01 : null;
                        MontageSelfPogIGCrossPostBucketPreview montageSelfPogIGCrossPostBucketPreview2 = montageViewerContent4.A03;
                        User user8 = montageSelfPogIGCrossPostBucketPreview2 != null ? montageSelfPogIGCrossPostBucketPreview2.A01 : null;
                        if ((user5 != null && user6 != null) || ((montageBucketKey3 != null && montageBucketKey4 != null && montageBucketKey3.equals(montageBucketKey4)) || ((user3 != null && user4 != null && user3.equals(user4)) || (user7 != null && user8 != null && C24750yX.areEqual(user7.A17, user8.A17))))) {
                            montageViewerContent = montageViewerContent5;
                        }
                    }
                    ImmutableList immutableListBuild2 = builder.build();
                    int iIndexOf2 = immutableListBuild2.indexOf(montageViewerContent);
                    Preconditions.checkElementIndex(iIndexOf2, immutableListBuild2.size(), "Initial item missing from play queue");
                    c68543Az = new C68543Az();
                    c68543Az.A01 = immutableListBuild2;
                    c68543Az.A00 = iIndexOf2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                c68543Az = C3LE.A00;
            }
            if (immutableListCopyOf.isEmpty()) {
                return;
            }
            C0X0 c0x0 = c2qr.A01;
            if (c0x0.A0a("montage_viewer_fragment") == null) {
                C145666r4 c145666r4 = (C145666r4) C273418w.A0D(c2qr.A0D);
                FbUserSession fbUserSession2 = c2qr.A03;
                EnumC143056mU enumC143056mU = EnumC143056mU.A05;
                C34365GKb c34365GKbA02 = c145666r4.A02(fbUserSession2, enumC143056mU);
                c34365GKbA02.A0M = c68543Az.A01;
                c34365GKbA02.A00 = c68543Az.A00;
                c34365GKbA02.A0G = str3 == null ? "" : str3;
                c34365GKbA02.A0A = C84p.A02(interfaceC877646s, A09(fbUserSession2, interfaceC877646s), "thread_list");
                c34365GKbA02.A0D = str3;
                C273418w.A0G(c2qr.A09);
                c34365GKbA02.A09 = GF9.A00(c2qr.A00, c2qr.A01, c2qr.A03, new C71773Rm(c2qr), enumC143056mU);
                c34365GKbA02.A02(c0x0);
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        InterfaceC875945w interfaceC875945wA00;
        InterfaceC872644c onInboxTrayInvisible;
        switch (c89744Gn.A01) {
            case -1933296085:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                C0U5 c0u5 = c27632Cyy.A01;
                View view = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                boolean z = ((C2S6) C1GB.A01(c41681s6).A00()).A02;
                C18Q.A0W(c0u5, view, accessibilityNodeInfoCompat);
                c0u5.A0Z(view, accessibilityNodeInfoCompat);
                if (z) {
                    accessibilityNodeInfoCompat.A0A(C0QJ.A0H);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -843172861:
                C3I8 c3i8 = (C3I8) obj;
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                View view2 = c3i8.A02;
                int i = c3i8.A00;
                Bundle bundle = c3i8.A01;
                C0U5 c0u52 = c3i8.A03;
                C24750yX.A0I(c41681s62, view2);
                C24750yX.A0G(c0u52, 4);
                if (i == 262144 && c41681s62.A02 != null) {
                    c41681s62.A0S(new C52122Sr(new Object[0], 0), "updateState:FriendsInboxUnitComponent.updateStoriesTrayAccessibleState");
                }
                return Boolean.valueOf(c0u52.A0W(view2, i, bundle));
            case 1065496236:
                interfaceC875945wA00 = ((C2QU) c89744Gn.A00.A01).A09;
                C24750yX.A0G(interfaceC875945wA00, 2);
                ((C476427v) C272118f.A01(67668)).A03(new C123595rm());
                onInboxTrayInvisible = new OnInboxTrayInvisible();
                break;
            case 1590505951:
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                C24750yX.A0G(c41681s63, 0);
                if (c41681s63.A02 != null) {
                    c41681s63.A0S(new C52122Sr(new Object[0], 0), "updateState:FriendsInboxUnitComponent.updateStoriesTrayAccessibleState");
                    return null;
                }
                return null;
            case 1706202311:
                InterfaceC875945w interfaceC875945w = ((C2QU) c89744Gn.A00.A01).A09;
                C24750yX.A0G(interfaceC875945w, 1);
                ((C476427v) C272118f.A01(67668)).A03(new C52282Ti());
                interfaceC875945w.Cjl(new OnInboxTrayVisible());
                interfaceC875945wA00 = C1ON.A00();
                onInboxTrayInvisible = new com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayVisible();
                break;
            default:
                return null;
        }
        interfaceC875945wA00.Cjl(onInboxTrayInvisible);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C2S6 c2s6 = (C2S6) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A02;
        C0X0 c0x0 = this.A00;
        C35751gX c35751gX = this.A05;
        C44791xx c44791xx = this.A04;
        C2QP c2qp = this.A07;
        C2QR c2qr = this.A03;
        InterfaceC881948z interfaceC881948z = this.A06;
        MigColorScheme migColorScheme = this.A08;
        boolean z = this.A0A;
        LifecycleOwner lifecycleOwner = this.A01;
        final String strA0O = c41681s6.A0O();
        final FbUserSession fbUserSession2 = this.A02;
        final C0X0 c0x02 = this.A00;
        final MigColorScheme migColorScheme2 = this.A08;
        Object obj = new Object(c0x02, fbUserSession2, migColorScheme2, strA0O) { // from class: X.2SF
            public final C0X0 A00;
            public final FbUserSession A01;
            public final MigColorScheme A02;
            public final String A03;

            {
                this.A03 = strA0O;
                this.A01 = fbUserSession2;
                this.A00 = c0x02;
                this.A02 = migColorScheme2;
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
            
                if (r1.equals(r0) == false) goto L14;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C2SF)) {
                        C2SF c2sf = (C2SF) obj2;
                        if (C24750yX.areEqual(this.A03, c2sf.A03)) {
                            FbUserSession fbUserSession3 = this.A01;
                            FbUserSession fbUserSession4 = c2sf.A01;
                            if (fbUserSession3 == null) {
                                if (fbUserSession4 != null) {
                                    return false;
                                }
                            }
                            C0X0 c0x03 = this.A00;
                            C0X0 c0x04 = c2sf.A00;
                            if (c0x03 != null) {
                                if (!c0x03.equals(c0x04)) {
                                    return false;
                                }
                            } else if (c0x04 != null) {
                                return false;
                            }
                            MigColorScheme migColorScheme3 = this.A02;
                            MigColorScheme migColorScheme4 = c2sf.A02;
                            if (migColorScheme3 != null) {
                                if (!migColorScheme3.equals(migColorScheme4)) {
                                    return false;
                                }
                            } else if (migColorScheme4 != null) {
                                return false;
                            }
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A03, this.A01, this.A00, this.A02, getClass()});
            }
        };
        AbstractC89334Eq abstractC89334EqA06 = (AbstractC89334Eq) c41681s6.A0N(obj, strA0O, 0);
        if (abstractC89334EqA06 == null) {
            abstractC89334EqA06 = A06(c41681s6, this.A02, this.A00, this.A08);
            c41681s6.A0U(obj, abstractC89334EqA06, strA0O, 0);
        }
        return A07(c41681s6, fbUserSession, c0x0, c35751gX, c44791xx, c2qp, c2qr, interfaceC881948z, migColorScheme, z, lifecycleOwner, abstractC89334EqA06, c2s6.A00, c2s6.A01);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C2S6();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C2S6 c2s6 = (C2S6) abstractC64162vT;
        final FbUserSession fbUserSession = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C2S7 c2s7 = new C2S7(0, c41681s6.A0C.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190008), false, 0);
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) new C4HW() { // from class: X.2SE
            @Override // p000X.C4HW
            public final void Chv(int i) {
                C55062d0 c55062d0 = (C55062d0) AbstractC29061Hl.A06(fbUserSession, 68024);
                C0M4 c0m4 = c55062d0.A07.A00;
                C1RX c1rx = (C1RX) c0m4.get();
                FbUserSession fbUserSession2 = c55062d0.A00;
                c1rx.A0d();
                if (!((MobileConfigUnsafeContext) C31991Xn.A01((C31991Xn) c55062d0.A03.A00.get())).Ac4(72340009616674677L) || ((C56442fb) C273418w.A0D(c55062d0.A08)).A01) {
                    C1ON.A00().Cjl(new com.facebook.messaging.analytics.ttrc.surface.inbox.event.OnInboxTrayVisible());
                    c55062d0.A05.A00.get();
                    int i2 = i - (C35791gc.A04(fbUserSession2) ? 1 : 0);
                    if (i2 <= 0) {
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342964550444406L)) {
                            C1ON.A00().Cjl(new OnInboxTrayFrameDrawn(i2));
                            return;
                        }
                        return;
                    }
                    C1RX c1rx2 = (C1RX) c0m4.get();
                    c1rx2.A0I(AbstractC10760Rg.A0V("inbox_tray/drawn/", c1rx2.A00 + 1));
                    if (!c1rx2.A05 && !c1rx2.A06) {
                        c1rx2.A0P("inbox_tray_drawn_item_count", i2);
                        User user = (User) c1rx2.A0D.A00.get();
                        if (user != null) {
                            c1rx2.A0P("logged_in_user_friends_count", user.A0H);
                        }
                        C1RX.A02(c1rx2);
                        c1rx2.A0N("inbox_tray/complete");
                    }
                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322993689743018L)) {
                        c1rx2.A0K("thread_list");
                    }
                    if (c1rx2.A00 == 0) {
                        ((AbstractC63092tJ) c1rx2).A00 = ((C0Js) c1rx2.A0F.A00.get()).now();
                    }
                    c1rx2.A05 = true;
                    c1rx2.A00++;
                    C1ON.A00().Cjl(new OnInboxTrayFrameDrawn(i2));
                    C2QP c2qp = (C2QP) c55062d0.A02.A00.get();
                    AbstractC18180ln.A0g(((FbUserSessionImpl) fbUserSession2).A00);
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324131855160528L)) {
                        C81783qr c81783qr = new C81783qr();
                        c81783qr.A01(C2KS.A0L, "type");
                        C18O.A10(new C81793qs(), c81783qr, C18O.A0Z());
                        C2QP.A03(C2KL.ONE_PX_IMPRESSION, null, c81783qr, null, c2qp);
                    }
                }
            }
        });
        c2s6.A02 = true;
        c2s6.A00 = c2s7;
        if (immutableListM411of != null) {
            c2s6.A01 = immutableListM411of;
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, Boolean.valueOf(this.A0A), this.A02, this.A00, this.A04, this.A07, this.A05, this.A01, this.A08, this.A03, this.A09};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
