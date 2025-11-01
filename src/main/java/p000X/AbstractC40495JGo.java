package p000X;

import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;

/* renamed from: X.JGo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40495JGo {
    public static final EnumC40059IzZ A00(ImagineEditCanvasParams imagineEditCanvasParams) {
        C24750yX.A0G(imagineEditCanvasParams, 0);
        switch (imagineEditCanvasParams.A02.A03.intValue()) {
            case 0:
            case 2:
                return EnumC40059IzZ.GENERATED;
            case 1:
            case 3:
                return EnumC40059IzZ.GENERATED_MEMU;
            default:
                return EnumC40059IzZ.UPLOADED;
        }
    }
}
