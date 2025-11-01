package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.filesharing.composer.FileShareCreation;
import com.facebook.messaging.filesharing.composer.FileShareDownload;
import com.facebook.messaging.filesharing.composer.event.ActivateFileSharingEvent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activate.event.ActivateEvent;
import com.facebook.xapp.messaging.composer.activity.event.ActivityResultEvent;
import com.facebook.xapp.messaging.composer.backpress.event.BackPressEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.6yQ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6yQ implements InterfaceC164527mK {
    public HashSet A00;
    public boolean A01;
    public final int A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final C113775Vj A05;
    public final InterfaceC164507mI A06;
    public final Long A07;

    public C6yQ(C149866yP c149866yP) {
        ThreadKey threadKey = c149866yP.A02;
        Preconditions.checkNotNull(threadKey);
        this.A04 = threadKey;
        Integer numValueOf = Integer.valueOf(c149866yP.A00);
        Preconditions.checkNotNull(numValueOf);
        this.A02 = numValueOf.intValue();
        this.A05 = c149866yP.A03;
        InterfaceC164507mI interfaceC164507mI = c149866yP.A04;
        Preconditions.checkNotNull(interfaceC164507mI);
        this.A06 = interfaceC164507mI;
        this.A07 = c149866yP.A05;
        FbUserSession fbUserSession = c149866yP.A01;
        Preconditions.checkNotNull(fbUserSession);
        this.A03 = fbUserSession;
        this.A00 = null;
    }

    public static final void A00(FbUserSession fbUserSession, FileShareDownload fileShareDownload, C113775Vj c113775Vj, C137236bs c137236bs, int i) throws Throwable {
        List list;
        MediaResource mediaResourceA0r;
        AbstractC93764aE.A13(c137236bs, fileShareDownload, fbUserSession);
        String strA0j = AbstractC93744aC.A0j();
        String strA01 = c113775Vj != null ? c113775Vj.A01(i) : null;
        AnonymousClass813 anonymousClass813 = new AnonymousClass813();
        anonymousClass813.A03("file");
        anonymousClass813.A04(AbstractC147366u7.A00(C0RG.A03));
        anonymousClass813.A02(AbstractC18180ln.A0g(strA0j));
        AbstractC93764aE.A10(c137236bs, anonymousClass813, strA0j);
        C272118f.A01(68201);
        if (C18N.A1X(C1CO.A08(), 36326047410576282L)) {
            MediaResource mediaResource = fileShareDownload.A00;
            Context context = c137236bs.A00;
            C7Sw c7Sw = new C7Sw();
            c7Sw.A00 = context;
            c7Sw.A01 = C273318u.A01(context, 100992);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C24750yX.A0G(mediaResource, 1);
            ImmutableList.Builder builder = ImmutableList.builder();
            builder.add((Object) mediaResource);
            ImmutableList immutableListBuild = builder.build();
            C32994Fgt c32994Fgt = (C32994Fgt) C273418w.A0D(c7Sw.A01);
            C24750yX.A0F(immutableListBuild);
            C1E6.A0E(new KJM(fbUserSession, c7Sw, c137236bs, strA01, strA0j), c32994Fgt.A01(fbUserSession, null, immutableListBuild), AbstractC93734aB.A1F(16397));
            return;
        }
        Context context2 = c137236bs.A00;
        C7Sw c7Sw2 = new C7Sw();
        c7Sw2.A00 = context2;
        c7Sw2.A01 = C273318u.A01(context2, 100992);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MediaResource mediaResource2 = fileShareDownload.A00;
        C24750yX.A0G(mediaResource2, 1);
        C09370Kj c09370KjA00 = null;
        try {
            ImmutableList.Builder builder2 = ImmutableList.builder();
            builder2.add((Object) mediaResource2);
            ImmutableList immutableListBuild2 = builder2.build();
            C32994Fgt c32994Fgt2 = (C32994Fgt) C273418w.A0D(c7Sw2.A01);
            C24750yX.A0F(immutableListBuild2);
            list = (List) c32994Fgt2.A01(fbUserSession, null, immutableListBuild2).get();
        } catch (Exception unused) {
        }
        if (list == null || (mediaResourceA0r = AbstractC93734aB.A0r(list, 0)) == null) {
            return;
        }
        c09370KjA00 = c7Sw2.A00(mediaResourceA0r);
        if (c09370KjA00 != null) {
            AbstractC40410JDb.A00(c09370KjA00, mediaResource2, c137236bs, strA01, strA0j);
        }
    }

    public static final void A01(ActivityResultEvent activityResultEvent, C137236bs c137236bs, InterfaceC164507mI interfaceC164507mI, Long l) throws IOException {
        Intent intent;
        Uri data;
        AbstractC93764aE.A13(c137236bs, activityResultEvent, interfaceC164507mI);
        if (activityResultEvent.A01 != -1 || activityResultEvent.A00 != interfaceC164507mI.BAI() || (intent = activityResultEvent.A02) == null || (data = intent.getData()) == null) {
            return;
        }
        long jA09 = AbstractC93754aD.A09(l) * 1048576;
        Context context = c137236bs.A00;
        if (jA09 >= 0) {
            try {
                AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(data, "r");
                if (assetFileDescriptorOpenAssetFileDescriptor != null) {
                    try {
                        if (assetFileDescriptorOpenAssetFileDescriptor.getLength() > jA09) {
                            assetFileDescriptorOpenAssetFileDescriptor.close();
                            long jLongValue = l != null ? l.longValue() : -1L;
                            C23061AwO c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(context);
                            c23061AwOA04.A0M(2132022773);
                            c23061AwOA04.A0J(C18O.A0f(context, Long.valueOf(jLongValue), 2132022772));
                            c23061AwOA04.A09(null);
                            c23061AwOA04.A0K(false);
                            c23061AwOA04.A03();
                            return;
                        }
                        assetFileDescriptorOpenAssetFileDescriptor.close();
                    } finally {
                    }
                }
            } catch (FileNotFoundException unused) {
            }
        }
        String type = context.getApplicationContext().getContentResolver().getType(data);
        if (type == null) {
            type = "";
        }
        C5VS c5vsA00 = C5VS.A00();
        c5vsA00.A0G = data;
        c5vsA00.A07(C5VO.A0A);
        c5vsA00.A0x = type;
        MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
        FileShareDownload fileShareDownload = new FileShareDownload();
        fileShareDownload.A00 = mediaResourceA0p;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC167517se.A02(c137236bs, fileShareDownload);
    }

    @Override // p000X.InterfaceC164527mK
    public /* bridge */ /* synthetic */ Set Aqu() {
        HashSet hashSet = this.A00;
        if (hashSet != null) {
            return hashSet;
        }
        HashSet hashSet2 = new HashSet(Arrays.asList(C75p.class, ActivateFileSharingEvent.class, FileShareDownload.class, DrawerExpandStatusChangedEvent.class, ActivateEvent.class, ActivityResultEvent.class, BackPressEvent.class, FileShareCreation.class));
        this.A00 = hashSet2;
        return hashSet2;
    }

    @Override // p000X.InterfaceC164527mK
    public String BKa() {
        return "FileShareComposerEntrypointPlugin";
    }

    @Override // p000X.InterfaceC164527mK
    public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) throws Throwable {
        C157877am c157877am;
        ComposerEvent fileShareCreation;
        C70J c70j;
        boolean z;
        boolean z2 = composerEvent instanceof FileShareCreation;
        if (!z2) {
            if (composerEvent instanceof ActivateFileSharingEvent) {
                if (!this.A01) {
                    this.A01 = true;
                }
                c70j = (C70J) interfaceC1518978u.AW9(C70J.class);
                z = true;
                C24750yX.A0G(c70j, 1);
                z2 = c70j.A06;
            } else if (composerEvent instanceof ActivateEvent) {
                if (!this.A01) {
                    this.A01 = true;
                }
                c70j = (C70J) interfaceC1518978u.AW9(C70J.class);
                z = false;
                C24750yX.A0G(c70j, 2);
                if (!c70j.A06) {
                    return;
                }
            } else {
                if (!(composerEvent instanceof C75p)) {
                    if (composerEvent instanceof ActivityResultEvent) {
                        if (!this.A01) {
                            this.A01 = true;
                        }
                        A01((ActivityResultEvent) composerEvent, c137236bs, this.A06, this.A07);
                        return;
                    }
                    if (composerEvent instanceof FileShareDownload) {
                        if (!this.A01) {
                            this.A01 = true;
                        }
                        A00(this.A03, (FileShareDownload) composerEvent, this.A05, c137236bs, this.A02);
                        return;
                    }
                    if (composerEvent instanceof BackPressEvent) {
                        if (!this.A01) {
                            this.A01 = true;
                        }
                        C70J c70j2 = (C70J) interfaceC1518978u.AW9(C70J.class);
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(c70j2, 3);
                        if (c70j2.A06) {
                            C157877am c157877am2 = new C157877am(c70j2);
                            c157877am2.A06 = false;
                            interfaceC1518978u.Cvj(new C70J(c157877am2));
                            AbstractC167517se.A00(c137236bs);
                            return;
                        }
                        return;
                    }
                    if (composerEvent instanceof DrawerExpandStatusChangedEvent) {
                        if (!this.A01) {
                            this.A01 = true;
                        }
                        DrawerExpandStatusChangedEvent drawerExpandStatusChangedEvent = (DrawerExpandStatusChangedEvent) composerEvent;
                        C70J c70j3 = (C70J) interfaceC1518978u.AW9(C70J.class);
                        C24750yX.A0G(drawerExpandStatusChangedEvent, 0);
                        C24750yX.A0G(c70j3, 2);
                        if (!c70j3.A06 || c70j3.A07 == drawerExpandStatusChangedEvent.isExpanded) {
                            return;
                        }
                        c157877am = new C157877am(c70j3);
                        c157877am.A07 = drawerExpandStatusChangedEvent.isExpanded;
                        interfaceC1518978u.Cvj(new C70J(c157877am));
                        return;
                    }
                    return;
                }
                if (!this.A01) {
                    this.A01 = true;
                }
                C70J c70j4 = (C70J) interfaceC1518978u.AW9(C70J.class);
                C75p c75p = (C75p) composerEvent;
                C24750yX.A0G(c137236bs, 0);
                C24750yX.A0G(c70j4, 1);
                C24750yX.A0G(c75p, 2);
                String name = c75p.A00.getName();
                Map map = C08O.A03;
                if (!C24750yX.areEqual(name, AbstractC069208n.A00(C70J.class)) || !c70j4.A02.isEmpty()) {
                    return;
                } else {
                    fileShareCreation = new FileShareCreation(c70j4.getClass());
                }
            }
            if (z2) {
                return;
            }
            c157877am = new C157877am(c70j);
            c157877am.A06 = z;
            interfaceC1518978u.Cvj(new C70J(c157877am));
            return;
        }
        if (!this.A01) {
            this.A01 = true;
        }
        C70J c70j5 = (C70J) interfaceC1518978u.AW9(C70J.class);
        InterfaceC164507mI interfaceC164507mI = this.A06;
        ThreadKey threadKey = this.A04;
        C24750yX.A0G(c137236bs, 0);
        C24750yX.A0G(c70j5, 2);
        C24750yX.A0G(interfaceC164507mI, 3);
        C24750yX.A0G(threadKey, 4);
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) C272118f.A01(16518)), C1OD.A02, "ls_1lc_feature_open");
        if (c62112rgA00.isSampled()) {
            C152787Cp c152787Cp = new C152787Cp();
            AbstractC93764aE.A0r(c152787Cp, threadKey);
            AbstractC93754aD.A18(C72M.A05, c152787Cp, c62112rgA00);
            c62112rgA00.Beo();
        }
        if (c70j5.A02.isEmpty()) {
            interfaceC164507mI.BdM(c137236bs);
            return;
        }
        fileShareCreation = C7VO.A00(C70J.class);
        AbstractC167517se.A02(c137236bs, fileShareCreation);
    }

    @Override // p000X.InterfaceC164527mK
    public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z) {
        if (z || this.A01) {
            return;
        }
        this.A01 = true;
    }
}
