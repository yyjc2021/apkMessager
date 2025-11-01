package com.facebook.privacy.e2ee;

import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class ChunkSize {
    public static final Companion Companion = new Companion();
    public static final int MINIMUM_CHUNK_SIZE;
    public static final ChunkSize defaultInstance;
    public final int chunkSizeInBytes;

    static {
        SizeUnit sizeUnit = SizeUnit.KILOBYTE;
        MINIMUM_CHUNK_SIZE = sizeUnit.toBytes(1);
        defaultInstance = new ChunkSize(8, sizeUnit);
    }

    public ChunkSize(int i) {
        if (i < MINIMUM_CHUNK_SIZE) {
            throw AbstractC10760Rg.A05("Invalid chunk size: ", " bytes", i);
        }
        this.chunkSizeInBytes = i;
    }

    public static final ChunkSize getDefaultInstance() {
        return defaultInstance;
    }

    public static final ChunkSize newInstance(int i) {
        return new ChunkSize(i, SizeUnit.KILOBYTE);
    }

    public boolean equals(Object obj) {
        return this == obj || (obj != null && C24750yX.A0T(this, obj) && this.chunkSizeInBytes == ((ChunkSize) obj).chunkSizeInBytes);
    }

    public final int getChunkSizeInBytes() {
        return this.chunkSizeInBytes;
    }

    public int hashCode() {
        return Arrays.hashCode(AnonymousClass001.A1Z(this.chunkSizeInBytes));
    }

    public String toString() {
        return AbstractC10760Rg.A0R("ChunkSize{mChunkSizeInBytes=", '}', this.chunkSizeInBytes);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final ChunkSize getDefaultInstance() {
            return ChunkSize.defaultInstance;
        }

        public final ChunkSize newInstance(int i) {
            return new ChunkSize(i, SizeUnit.KILOBYTE);
        }

        public Companion() {
        }
    }

    public /* synthetic */ ChunkSize(int i, SizeUnit sizeUnit, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, sizeUnit);
    }

    public ChunkSize(int i, SizeUnit sizeUnit) {
        this(sizeUnit.toBytes(i));
    }
}
