package p000X;

import com.facebook.onecamera.components.mediapipeline.p083gl.context.igl.IglTexture;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.Ozh, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51739Ozh extends QPw {
    public final IglTexture A00;

    public C51739Ozh(IglTexture iglTexture) {
        C24750yX.A0G(iglTexture, 1);
        C53901QiH c53901QiH = new C53901QiH();
        c53901QiH.A07 = true;
        c53901QiH.A03 = iglTexture.getTarget();
        c53901QiH.A01 = iglTexture.getHandle();
        c53901QiH.A04 = iglTexture.getWidth();
        c53901QiH.A02 = iglTexture.getHeight();
        Iterator itA12 = AnonymousClass001.A12(iglTexture.getParams());
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c53901QiH.A02(AbstractC50864Ofz.A0G(entryA13), AbstractC50864Ofz.A0F(entryA13));
        }
        super(c53901QiH);
        this.A00 = iglTexture;
    }

    @Override // p000X.QPw
    public boolean A01() {
        this.A00.release();
        return super.A01();
    }
}
