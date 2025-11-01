package com.facebook.bitmaps;

import android.graphics.Bitmap;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.media.upload.photo.model.UploadFile;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C18N;
import p000X.C1CO;
import p000X.C52527Pou;
import p000X.C54331R1c;
import p000X.InterfaceC55900Rs2;
import p000X.InterfaceC76673fl;
import p000X.QQ3;

/* loaded from: classes10.dex */
public class SpectrumImageResizer implements InterfaceC55900Rs2, CallerContextable {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    private InterfaceC55900Rs2 A00() {
        return (InterfaceC55900Rs2) (C18N.A1X(C1CO.A08(), 36310804582237660L) ? this.A00 : this.A01).get();
    }

    @Override // p000X.InterfaceC55900Rs2
    public C52527Pou Cto(QQ3 qq3, UploadFile uploadFile, String str) {
        AbstractC93764aE.A0i();
        return A00().Cto(qq3, uploadFile, str);
    }

    @Override // p000X.InterfaceC55900Rs2
    public C52527Pou Ctp(QQ3 qq3, String str, String str2) {
        AbstractC93764aE.A0i();
        return A00().Ctp(qq3, str, str2);
    }

    @Override // p000X.InterfaceC55900Rs2
    public Bitmap Ctq(String str, int i, int i2) {
        AbstractC93764aE.A0i();
        return A00().Ctq(str, i, i2);
    }

    @Override // p000X.InterfaceC55900Rs2
    public void D4y() {
        ((C54331R1c) this.A00.get()).D4y();
        ((SpectrumImageResizerImpl) this.A01.get()).D4y();
    }
}
