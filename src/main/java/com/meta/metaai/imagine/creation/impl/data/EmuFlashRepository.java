package com.meta.metaai.imagine.creation.impl.data;

import android.app.Application;
import android.graphics.Bitmap;
import com.facebook.proxygen.TraceFieldType;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import p000X.AbstractC066207a;
import p000X.AbstractC08010Dg;
import p000X.AbstractC10760Rg;
import p000X.AbstractC41987JtI;
import p000X.AnonymousClass001;
import p000X.C066307b;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C39433Iox;
import p000X.C39486Ipp;
import p000X.C40318J9n;
import p000X.C40319J9o;
import p000X.C42000JtW;
import p000X.C43305Kcn;
import p000X.InterfaceC09350Kg;
import p000X.JGU;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class EmuFlashRepository {
    public Application A00;
    public C42000JtW A01;
    public C39486Ipp A02;
    public ImageAspectRatio A03;
    public ImagineNetworkService A04;

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00f3, code lost:
    
        if (r1 == r7) goto L67;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(C40319J9o c40319J9o, InterfaceC09350Kg interfaceC09350Kg) throws NumberFormatException {
        C43305Kcn c43305Kcn;
        int iA03;
        EmuFlashRepository emuFlashRepository;
        C40319J9o c40319J9o2;
        String strA02;
        ImagineGeneratedMedia imagineGeneratedMedia;
        C40319J9o c40319J9o3;
        if (C43305Kcn.A00(4, interfaceC09350Kg)) {
            c43305Kcn = (C43305Kcn) interfaceC09350Kg;
            int i = c43305Kcn.A01;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43305Kcn.A01 = i - Integer.MIN_VALUE;
            } else {
                c43305Kcn = new C43305Kcn(this, interfaceC09350Kg, 4);
            }
        }
        Object objA09 = c43305Kcn.A05;
        C0AY c0ay = C0AY.A02;
        int i2 = c43305Kcn.A01;
        if (i2 == 0) {
            C0AX.A01(objA09);
            iA03 = AbstractC066207a.A03(AbstractC08010Dg.A00, new C066307b(0, 2147483646));
            C42000JtW c42000JtW = this.A01;
            C42000JtW.A00(c42000JtW).markerStart(325725822, iA03);
            C42000JtW.A00(c42000JtW).markerPoint(325725822, iA03, "query_begin");
            c42000JtW.A0A("entry_point", c42000JtW.A02, iA03);
            c42000JtW.A0A("surface_session_id", c42000JtW.A04, iA03);
            c42000JtW.A0A("bottom_sheet_session_id", c42000JtW.A01, iA03);
            ImagineNetworkService imagineNetworkService = this.A04;
            String str = c40319J9o.A01;
            int i3 = c40319J9o.A00;
            ImageAspectRatio imageAspectRatio = this.A03;
            String str2 = c40319J9o.A02;
            c43305Kcn.A02 = this;
            c43305Kcn.A03 = c40319J9o;
            c43305Kcn.A00 = iA03;
            c43305Kcn.A01 = 1;
            objA09 = imagineNetworkService.A09(imageAspectRatio, str, str2, c43305Kcn, i3);
            if (objA09 != c0ay) {
                emuFlashRepository = this;
                c40319J9o2 = c40319J9o;
            }
            return c0ay;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            iA03 = c43305Kcn.A00;
            imagineGeneratedMedia = (ImagineGeneratedMedia) c43305Kcn.A04;
            Object obj = c43305Kcn.A03;
            emuFlashRepository = (EmuFlashRepository) c43305Kcn.A02;
            C0AX.A01(objA09);
            c40319J9o3 = obj;
            Bitmap bitmap = (Bitmap) objA09;
            if (bitmap == null) {
                return null;
            }
            C24750yX.A0G(imagineGeneratedMedia, 1);
            C40318J9n c40318J9n = new C40318J9n();
            c40318J9n.A02 = imagineGeneratedMedia;
            c40318J9n.A01 = bitmap;
            c40318J9n.A00 = iA03;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            emuFlashRepository.A02.A00.put(c40319J9o3, c40318J9n);
            return c40318J9n;
        }
        iA03 = c43305Kcn.A00;
        Object obj2 = c43305Kcn.A03;
        emuFlashRepository = (EmuFlashRepository) c43305Kcn.A02;
        C0AX.A01(objA09);
        c40319J9o2 = obj2;
        JGU jgu = (JGU) objA09;
        if (!(jgu instanceof C25860CHg)) {
            if (!(jgu instanceof C39433Iox)) {
                throw C18N.A16();
            }
            Object obj3 = ((C39433Iox) jgu).A00;
            if (obj3 instanceof ImagineError.IgnoreMEmu) {
                return null;
            }
            C42000JtW c42000JtW2 = emuFlashRepository.A01;
            ImagineError imagineError = (ImagineError) obj3;
            C24750yX.A0G(imagineError, 0);
            String strA01 = imagineError.A01();
            if (strA01 == null || (strA02 = AbstractC10760Rg.A0k(imagineError.A02(), ": ", strA01)) == null) {
                strA02 = imagineError.A02();
            }
            c42000JtW2.A06(strA02);
            return null;
        }
        C42000JtW c42000JtW3 = emuFlashRepository.A01;
        imagineGeneratedMedia = (ImagineGeneratedMedia) ((C25860CHg) jgu).A00;
        c42000JtW3.A0A(TraceFieldType.RequestID, imagineGeneratedMedia.A0C, iA03);
        c42000JtW3.A0A("response_id", imagineGeneratedMedia.A0D, iA03);
        C42000JtW.A00(c42000JtW3).markerPoint(325725822, iA03, "query_end");
        String str3 = imagineGeneratedMedia.A08;
        String str4 = imagineGeneratedMedia.A0F;
        Application application = emuFlashRepository.A00;
        long j = Long.parseLong(str3);
        c43305Kcn.A02 = emuFlashRepository;
        c43305Kcn.A03 = c40319J9o2;
        c43305Kcn.A04 = imagineGeneratedMedia;
        c43305Kcn.A00 = iA03;
        c43305Kcn.A01 = 2;
        objA09 = AbstractC41987JtI.A03(application, str4, c43305Kcn, j);
        c40319J9o3 = c40319J9o2;
    }
}
