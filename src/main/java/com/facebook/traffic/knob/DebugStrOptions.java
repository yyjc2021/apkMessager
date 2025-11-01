package com.facebook.traffic.knob;

import java.util.Set;
import p000X.AnonymousClass001;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class DebugStrOptions {
    public Set allowListByFieldId;

    public final class Builder {
        public Set allowListByFieldId = AnonymousClass001.A0x();

        public Builder allowListByFieldId(Set set) {
            this.allowListByFieldId = set;
            return this;
        }

        public DebugStrOptions build() {
            return new DebugStrOptions(this);
        }
    }

    public DebugStrOptions(Builder builder) {
        this.allowListByFieldId = builder.allowListByFieldId;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public DebugStrOptions(Set set) {
        this.allowListByFieldId = set;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public Set getAllowListByFieldId() {
        return this.allowListByFieldId;
    }

    public /* synthetic */ DebugStrOptions(Builder builder, AbstractC02581 abstractC02581) {
        this(builder);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
