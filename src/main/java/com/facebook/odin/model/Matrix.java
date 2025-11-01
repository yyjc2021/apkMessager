package com.facebook.odin.model;

import kotlinx.serialization.Serializable;
import p000X.C08O;
import p000X.C47R;
import p000X.C55420Rha;
import p000X.C55450Ri4;

@Serializable
/* loaded from: classes9.dex */
public final class Matrix {
    public float[][] A00;
    public static final Companion Companion = new Companion();
    public static final C47R[] A01 = {new C55420Rha(new C08O(float[].class), C55450Ri4.A00)};

    public final class Companion {
        public final C47R serializer() {
            return Matrix$$serializer.INSTANCE;
        }
    }
}
