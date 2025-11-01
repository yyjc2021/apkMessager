package com.facebook.fbavatar.artifacto.datasource;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import java.util.Iterator;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22359AkK;
import p000X.AbstractC42681u7;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.BT1;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NX;
import p000X.C17700kr;
import p000X.C18P;
import p000X.C22613AoX;
import p000X.C26136CTj;
import p000X.ECS;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;
import p000X.InterfaceExecutorC879147r;
import p000X.LAD;
import p000X.Ns7;

/* loaded from: classes6.dex */
public final class AvatarFeatureConfigMsys$observeFeatureConfig$$inlined$map$1$2 implements InterfaceC17470kT {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C26136CTj A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ InterfaceC17470kT A04;

    public AvatarFeatureConfigMsys$observeFeatureConfig$$inlined$map$1$2(C26136CTj c26136CTj, String str, String str2, InterfaceC17470kT interfaceC17470kT, int i) {
        this.A04 = interfaceC17470kT;
        this.A01 = c26136CTj;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /* JADX WARN: Type inference failed for: r9v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C22613AoX c22613AoXA00;
        InterfaceC17470kT interfaceC17470kT;
        Object objA0t;
        ECS ecs;
        String strA16;
        if (C22613AoX.A03(12, interfaceC09350Kg)) {
            c22613AoXA00 = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoXA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoXA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoXA00 = C22613AoX.A00(this, interfaceC09350Kg, 12);
            }
        }
        Object objA00 = c22613AoXA00.A03;
        Object obj2 = C0AY.A02;
        int i2 = c22613AoXA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            InterfaceC17470kT interfaceC17470kT2 = this.A04;
            C26136CTj c26136CTj = this.A01;
            LAD lad = c26136CTj.A01;
            long j = Long.parseLong(this.A03);
            String str = this.A02;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = lad.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new Ns7(lad, mailboxFutureImplA04, str, 0, j), false);
            C0NX c0nx = c26136CTj.A03;
            long j2 = c26136CTj.A00;
            Integer numA0k = AbstractC22352AkD.A0k(this.A00);
            C22613AoX.A01(this, interfaceC17470kT2, c22613AoXA00, 1);
            objA00 = AbstractC42681u7.A00(c22613AoXA00, AbstractC22353AkE.A14(), new AvatarArtifactMsysExtensionsKt$awaitTimeout$2(mailboxFutureImplA04, c0nx, numA0k, null, null, j2));
            interfaceC17470kT = interfaceC17470kT2;
            if (objA00 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                return C0Es.A00;
            }
            InterfaceC17470kT interfaceC17470kT3 = (InterfaceC17470kT) c22613AoXA00.A02;
            C0AX.A01(objA00);
            interfaceC17470kT = interfaceC17470kT3;
        }
        MailboxNullable mailboxNullable = (MailboxNullable) objA00;
        if (mailboxNullable == null || (ecs = (ECS) mailboxNullable.value) == null) {
            objA0t = C17700kr.A00;
        } else {
            C066307b c066307bA14 = AbstractC22359AkK.A14(ecs);
            objA0t = AnonymousClass001.A0t();
            Iterator it = c066307bA14.iterator();
            while (it.hasNext()) {
                int iA03 = AbstractC22352AkD.A03(it);
                String strA162 = AbstractC93734aB.A16(ecs, iA03, 0);
                if (strA162 != null && (strA16 = AbstractC93734aB.A16(ecs, iA03, 1)) != null) {
                    objA0t.add(new BT1(strA162, strA16, 1));
                }
            }
        }
        c22613AoXA00.A01 = null;
        c22613AoXA00.A02 = null;
        c22613AoXA00.A00 = 2;
        if (interfaceC17470kT.emit(objA0t, c22613AoXA00) == obj2) {
            return obj2;
        }
        return C0Es.A00;
    }
}
