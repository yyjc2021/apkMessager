package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.omnistore.Collection;
import com.facebook.omnistore.CollectionName;
import com.facebook.omnistore.Delta;
import com.facebook.omnistore.IndexedFields;
import com.facebook.omnistore.Omnistore;
import com.facebook.omnistore.module.OmnistoreComponent;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2nE */
/* loaded from: classes2.dex */
public final class C59652nE implements OmnistoreComponent {
    public static final String A08;
    public CollectionName A00;
    public final C273418w A01 = C273518x.A00(65727);
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final Context A06;
    public final InterfaceC75813df A07;

    static {
        String name = C59652nE.class.getName();
        C24750yX.A0C(name);
        A08 = name;
    }

    public C59652nE() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A06 = contextA00;
        this.A02 = C273518x.A00(66011);
        this.A03 = C273318u.A00(100794);
        this.A05 = C273318u.A00(16874);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        C273318u.A01(contextA002, 16869);
        this.A04 = C273518x.A00(98410);
        C59662nF c59662nF = new InterfaceC75813df() { // from class: X.2nF
            public C59662nF() {
            }

            @Override // p000X.InterfaceC75813df
            public final void CFN() {
                C59652nE c59652nE = this.A00;
                if (((C59752nT) C273418w.A0D(c59652nE.A04)).A03(C0RG.A01)) {
                    return;
                }
                ((C59742nS) C273418w.A0D(c59652nE.A05)).A00(c59652nE, AnonymousClass001.A0k());
            }
        };
        this.A07 = c59662nF;
        C59642nD c59642nD = (C59642nD) C272118f.A01(98434);
        synchronized (c59642nD) {
            c59642nD.A00.add(c59662nF);
        }
    }

    @Override // p000X.InterfaceC76413fH
    public IndexedFields BT6(String str, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        try {
            C273418w.A0G(this.A03);
            return C3KD.A00(byteBuffer);
        } catch (Exception e) {
            C273418w.A06(this.A01).softReport(A08, "indexObject", e);
            return new IndexedFields();
        }
    }

    @Override // p000X.InterfaceC76413fH
    public void Bzx() {
    }

    @Override // p000X.InterfaceC76413fH
    public void Bzy() {
    }

    @Override // p000X.InterfaceC76413fH
    public void Bzz(List list) {
        C24750yX.A0G(list, 0);
        FbUserSession fbUserSessionA05 = C273418w.A05(this.A02);
        C24750yX.A0G(fbUserSessionA05, 1);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSessionA05, 100795);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Delta delta = (Delta) it.next();
            if (delta.getType() == 1) {
                ByteBuffer blob = delta.getBlob();
                if (blob == null) {
                    throw AnonymousClass001.A0O();
                }
                C32423FJq c32423FJqA00 = C32423FJq.A00(blob);
                C32745Fai c32745Fai = (C32745Fai) c29931Lm.get();
                C24750yX.A0F(c32423FJqA00);
                try {
                    Message messageA00 = c32745Fai.A03.A00(c32423FJqA00);
                    MontageMetadata montageMetadata = messageA00.A0X;
                    String str = montageMetadata != null ? montageMetadata.A0L : null;
                    String str2 = messageA00.A1n;
                    if ((str2 == null || !str2.equalsIgnoreCase("ARCHIVED") || str == null) && (str = messageA00.A1f) == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C64N c64n = c32745Fai.A02;
                    c64n.A08(messageA00, str);
                    if (c64n.A03(str) != null) {
                        c32745Fai.A01.A00(c32423FJqA00);
                    }
                } catch (Exception e) {
                    C18960nH.A0J(c32745Fai.A04, "Failed to parse non user story", e);
                }
            } else if (delta.getType() == 2) {
                C32745Fai c32745Fai2 = (C32745Fai) c29931Lm.get();
                String primaryKey = delta.getPrimaryKey();
                C24750yX.A0C(primaryKey);
                c32745Fai2.A02.A08(null, primaryKey);
                ((C34161G9y) C273418w.A0D(c32745Fai2.A01.A05)).A00(primaryKey);
            }
        }
    }

    @Override // p000X.InterfaceC76413fH
    public void CUz(int i) {
    }

    @Override // com.facebook.omnistore.module.OmnistoreComponent
    public String getCollectionLabel() {
        return "messenger_montage_non_user";
    }

    @Override // com.facebook.omnistore.module.OmnistoreComponent
    public void onCollectionAvailable(Collection collection) {
        C24750yX.A0G(collection, 0);
        C0M4 c0m4 = this.A04.A00;
        C59752nT c59752nT = (C59752nT) c0m4.get();
        Integer num = C0RG.A01;
        boolean zA03 = c59752nT.A03(num);
        ((C59752nT) c0m4.get()).A01(collection, num);
        if (zA03) {
            return;
        }
        try {
            C32745Fai c32745Fai = (C32745Fai) AbstractC29061Hl.A06(C273418w.A05(this.A02), 100795);
            C4GG c4ggA0e = C18N.A0e(c32745Fai.A00.A00(num));
            while (c4ggA0e.hasNext()) {
                C4GG c4ggA0e2 = C18N.A0e(((C32982Fgf) c4ggA0e.next()).A03);
                while (c4ggA0e2.hasNext()) {
                    C32423FJq c32423FJq = (C32423FJq) c4ggA0e2.next();
                    try {
                        GB5 gb5 = c32745Fai.A03;
                        C24750yX.A0F(c32423FJq);
                        Message messageA00 = gb5.A00(c32423FJq);
                        MontageMetadata montageMetadata = messageA00.A0X;
                        String str = montageMetadata != null ? montageMetadata.A0L : null;
                        String str2 = messageA00.A1n;
                        if ((str2 == null || !str2.equalsIgnoreCase("ARCHIVED") || str == null) && (str = messageA00.A1f) == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c32745Fai.A02.A08(messageA00, str);
                    } catch (Exception e) {
                        C18960nH.A0J(c32745Fai.A04, "Failed to parse non user story", e);
                    }
                }
            }
        } catch (Exception e2) {
            C273418w.A06(this.A01).softReport(A08, "onCollectionAvailable", e2);
        }
    }

    @Override // com.facebook.omnistore.module.OmnistoreComponent
    public void onCollectionInvalidated() {
        ((C59752nT) this.A04.A00.get()).A02(C0RG.A01);
    }

    @Override // com.facebook.omnistore.module.OmnistoreComponent
    public C59712nP provideSubscriptionInfo(Omnistore omnistore) {
        C24750yX.A0G(omnistore, 0);
        CollectionName.Builder builderCreateCollectionNameBuilder = omnistore.createCollectionNameBuilder(getCollectionLabel());
        builderCreateCollectionNameBuilder.addSegment(((FbUserSessionImpl) ((C19p) this.A02.A00.get()).A02()).A02);
        builderCreateCollectionNameBuilder.addDeviceId();
        CollectionName collectionNameBuild = builderCreateCollectionNameBuilder.build();
        C24750yX.A0C(collectionNameBuild);
        this.A00 = collectionNameBuild;
        return new C59712nP(collectionNameBuild, C0RG.A01);
    }
}
