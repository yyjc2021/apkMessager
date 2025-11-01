package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.services.gallerypicker.GalleryPickerServiceContent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A2B {
    public FbUserSession A00;
    public C8HY A01;
    public C8HU A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public InterfaceC22267Ain A08;
    public C200229dk A09;
    public C208739vv A0A;
    public C8I7 A0B;
    public List A0C;
    public List A0D;
    public C0K4 A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;

    public static final void A00(InterfaceC22267Ain interfaceC22267Ain, A2B a2b) {
        a2b.A03(interfaceC22267Ain);
        C273418w.A0G(a2b.A03);
        if (C123985sb.A00(a2b.A00)) {
            return;
        }
        a2b.A0G = false;
    }

    public static final void A01(A2B a2b) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.addAll(a2b.A0D);
        arrayListA0t.add(a2b.A0E.getValue());
        a2b.A0C = arrayListA0t;
        C273418w.A0E(a2b.A06).execute(new RunnableC21519APv(a2b));
        C273418w.A0E(a2b.A07).execute(new RunnableC21518APu(a2b));
    }

    public void A02() {
        if (this.A0D.isEmpty()) {
            A03((InterfaceC22267Ain) this.A0E.getValue());
            this.A0H = true;
            return;
        }
        this.A0H = false;
        List list = this.A0D;
        AD4 ad4 = (AD4) list.get(new Random().nextInt(list.size()));
        if ((C24750yX.areEqual(ad4.A00, Uri.EMPTY) ? C0RG.A0C : ad4.A01) == C0RG.A0C) {
            A00(ad4, this);
            return;
        }
        if (this.A08 == null) {
            A00((InterfaceC22267Ain) this.A0E.getValue(), this);
        }
        ad4.A00(new AD6(this), C273418w.A0E(this.A06));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069 A[Catch: all -> 0x00ba, TryCatch #0 {all -> 0x00ba, blocks: (B:3:0x0002, B:5:0x000a, B:9:0x0012, B:12:0x001f, B:14:0x0023, B:16:0x002a, B:18:0x0042, B:20:0x0046, B:25:0x005d, B:26:0x0061, B:28:0x0069, B:29:0x006c, B:31:0x0070, B:32:0x0073, B:42:0x0097, B:36:0x0083, B:22:0x0058), top: B:72:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070 A[Catch: all -> 0x00ba, TryCatch #0 {all -> 0x00ba, blocks: (B:3:0x0002, B:5:0x000a, B:9:0x0012, B:12:0x001f, B:14:0x0023, B:16:0x002a, B:18:0x0042, B:20:0x0046, B:25:0x005d, B:26:0x0061, B:28:0x0069, B:29:0x006c, B:31:0x0070, B:32:0x0073, B:42:0x0097, B:36:0x0083, B:22:0x0058), top: B:72:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(InterfaceC22267Ain interfaceC22267Ain) {
        InterfaceC22267Ain interfaceC22267Ain2;
        C8I7 c8i7;
        C8HY c8hy;
        boolean z;
        C8HY c8hy2;
        C208739vv c208739vv;
        boolean z2;
        InterfaceC22260Aig interfaceC22260AigA00;
        Uri uri;
        try {
            if (!C24750yX.areEqual(this.A08, interfaceC22267Ain)) {
                InterfaceC22267Ain interfaceC22267Ain3 = this.A08;
                List listA07 = null;
                if (interfaceC22267Ain3 == null) {
                    interfaceC22267Ain3 = null;
                }
                if (interfaceC22267Ain != null) {
                    InterfaceC22267Ain interfaceC22267Ain4 = interfaceC22267Ain;
                    if (((AD4) interfaceC22267Ain).A02 == -4) {
                        interfaceC22267Ain4 = null;
                    }
                    this.A08 = interfaceC22267Ain;
                    if (interfaceC22267Ain == null || (uri = ((AD4) interfaceC22267Ain).A00) == null) {
                        c8hy2 = this.A01;
                        if (c8hy2 != null) {
                            interfaceC22260AigA00 = C8QT.A00(c8hy2.A02);
                            if (interfaceC22260AigA00 != null) {
                                interfaceC22260AigA00.CzV(listA07);
                            }
                        }
                        c208739vv = this.A0A;
                        if (c208739vv != null) {
                            c208739vv.A00(interfaceC22267Ain3, interfaceC22267Ain4);
                        }
                        C273418w.A0G(this.A03);
                        if (C123985sb.A00(this.A00)) {
                            if (interfaceC22267Ain != null && !interfaceC22267Ain.equals((InterfaceC22267Ain) this.A0E.getValue())) {
                            }
                        } else {
                            z2 = interfaceC22267Ain != null;
                        }
                        this.A0G = z2;
                    } else {
                        C273418w.A0G(this.A03);
                        if (C18N.A1V(C1DO.A0A, C1CO.A0B(this.A00, 0), 36313901243637668L) && (c8hy2 = this.A01) != null) {
                            String path = uri.getPath();
                            GalleryPickerServiceContent galleryPickerServiceContent = new GalleryPickerServiceContent();
                            galleryPickerServiceContent.mOrientation = 0;
                            galleryPickerServiceContent.mFilePath = path;
                            galleryPickerServiceContent.mIsPhoto = true;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            listA07 = C24750yX.A07(galleryPickerServiceContent);
                            interfaceC22260AigA00 = C8QT.A00(c8hy2.A02);
                            if (interfaceC22260AigA00 != null) {
                            }
                        }
                        c208739vv = this.A0A;
                        if (c208739vv != null) {
                        }
                        C273418w.A0G(this.A03);
                        if (C123985sb.A00(this.A00)) {
                        }
                        this.A0G = z2;
                    }
                }
            }
            if (interfaceC22267Ain2 != null) {
                if (!z) {
                    return;
                }
            }
        } finally {
            interfaceC22267Ain2 = this.A08;
            if ((interfaceC22267Ain2 == null || (interfaceC22267Ain2 instanceof AD4)) && (c8i7 = this.A0B) != null && c8i7.A0F() && (c8hy = this.A01) != null) {
                c8hy.A03(AbstractC203009k3.A00(interfaceC22267Ain2 == null));
            }
        }
    }
}
